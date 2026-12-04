package io.github.jackwener.dsh.core.provider

/**
 * The per-conversation context budget.
 *
 * The app never assembles the model's request: it sends the new message with `session/prompt` and the
 * engine (`:engine`, Node) owns the history, so trimming has to happen there. dsh ships that machinery
 * as `@deepseek-ai/dsh-compaction-basic`, which the app configures through
 * `$DSH_HOME/android/app-layer.patch.yml` (`renderProfilePatch`). This object holds the numbers.
 *
 * How the engine applies them (`dsh-compaction-basic/lib/index.js`):
 * ```
 * messageBudget   = contextWindow - reservedCompletionTokens
 * pressureBudget  = messageBudget - headroomTokens
 * thresholdTokens = min(contextWindow * thresholdRatio, pressureBudget)   // when to compact
 * retainTokens    = messageBudget * retainRatio                           // how much stays verbatim
 * ```
 * On crossing `thresholdRatio` it asks the summarization model to condense the oldest part of the
 * conversation into one summary message and replaces those turns with it.
 *
 * The values come from 设置 → 模型服务 → 上下文 ([apply] is called before every engine start); the
 * defaults below are what a fresh install runs with.
 */
object ContextBudget {
    /** Default ceiling for the window this app tells the engine and shows in the composer ring. */
    const val DEFAULT_MAX_TOKENS = 500_000L

    /** dsh's own default is 80 %; a phone agent compacts much earlier to stay cheap. */
    const val DEFAULT_COMPACT_PERCENT = 30

    /**
     * Fraction kept verbatim after a compaction (dsh's default is 16 %). It must stay below the
     * compaction ratio — `dsh-compaction-basic` rejects `retainRatio >= thresholdRatio`.
     */
    const val DEFAULT_RETAIN_PERCENT = 15

    /** The light model that writes the summary. */
    const val SUMMARIZER_MODEL = "deepseek-flash"

    /**
     * Tool results longer than [PRUNE_THRESHOLD] characters keep their first [PRUNE_HEAD] and last
     * [PRUNE_TAIL]; the middle is replaced by a marker (`dsh-compaction-tool-result-pruner`). Cheap and
     * shape-preserving: a 12K-char directory listing becomes ~5K without one summarization call.
     */
    const val PRUNE_THRESHOLD = 8192
    const val PRUNE_HEAD = 4096
    const val PRUNE_TAIL = 1024

    /** Smallest gap the engine accepts between the compaction and the retention ratio. */
    private const val MIN_GAP_PERCENT = 1

    @Volatile private var capTokens: Long = DEFAULT_MAX_TOKENS
    @Volatile private var compactPercent: Int = DEFAULT_COMPACT_PERCENT
    @Volatile private var retainPercent: Int = DEFAULT_RETAIN_PERCENT

    /** The window cap in tokens. */
    val MAX_CONTEXT_TOKENS: Long get() = capTokens

    /** Compact at this fraction of the window. */
    val COMPACT_AT: Double get() = compactPercent / 100.0

    /** Keep this fraction verbatim after a compaction. */
    val RETAIN: Double get() = retainPercent / 100.0

    /** Adopt the user's settings; call before the engine patch is rendered. */
    fun apply(cap: Long, compactPercent: Int, retainPercent: Int) {
        val c = compactPercent.coerceIn(5, 95)
        val r = retainPercent.coerceIn(1, c - MIN_GAP_PERCENT)
        capTokens = cap.coerceIn(4_096L, 10_000_000L)
        this.compactPercent = c
        this.retainPercent = r
    }

    /** The window this app tells the engine and shows in the composer ring: never above the cap. */
    fun cap(window: Long): Long = minOf(window, capTokens)

    /** Headroom to reserve on a route whose window is known to be larger than the cap. */
    fun headroomFor(window: Long?): Long? =
        if (window == null || window <= capTokens) null else window - capTokens
}
