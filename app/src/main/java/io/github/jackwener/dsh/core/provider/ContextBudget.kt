package io.github.jackwener.dsh.core.provider

/**
 * The per-conversation context budget.
 *
 * The app never assembles the model's request: it sends the new message with `session/prompt` and the
 * engine (`:engine`, Node) owns the history, so trimming has to happen there. dsh ships that machinery
 * as `@deepseek-ai/dsh-compaction-basic`, which the app already configures through
 * `$DSH_HOME/android/app-layer.patch.yml` (`renderProfilePatch`). This object is the app's policy for it.
 *
 * How the engine applies it (`dsh-compaction-basic/lib/index.js`):
 * ```
 * messageBudget   = contextWindow - reservedCompletionTokens
 * pressureBudget  = messageBudget - headroomTokens
 * thresholdTokens = min(contextWindow * thresholdRatio, pressureBudget)   // when to compact
 * retainTokens    = messageBudget * retainRatio                           // how much stays verbatim
 * ```
 * On crossing [COMPACT_AT] it asks the summarization model to condense the oldest part of the
 * conversation into one summary message and replaces those turns with it, so a long session costs a
 * summary instead of its whole transcript.
 */
object ContextBudget {
    /**
     * The ceiling a request is kept under, in tokens. The engine compacts before reaching it and dsh
     * retries once on `CONTEXT_WINDOW_EXCEEDED`, so a conversation does not run past it.
     */
    const val MAX_CONTEXT_TOKENS = 500_000L

    /** Compact once request pressure reaches this fraction of the window (dsh's default is 0.8). */
    const val COMPACT_AT = 0.30

    /**
     * Fraction of the budget that stays verbatim after a compaction (dsh's default is 0.16).
     * `dsh-compaction-basic` refuses `retainRatio >= thresholdRatio`, so with [COMPACT_AT] = 0.30
     * roughly half of the trigger footprint is the most that can be kept: 0.15.
     */
    const val RETAIN = 0.15

    /** The light model that writes the summary. */
    const val SUMMARIZER_MODEL = "deepseek-flash"

    /**
     * Tool results longer than [PRUNE_THRESHOLD] characters keep their first [PRUNE_HEAD] and last
     * [PRUNE_TAIL]; the middle is replaced by a marker (`dsh-compaction-tool-result-pruner`). Cheap and
     * shape-preserving: a 12K-char directory listing becomes ~5K without one summarization call, so the
     * expensive compaction runs far less often.
     */
    const val PRUNE_THRESHOLD = 8192
    const val PRUNE_HEAD = 4096
    const val PRUNE_TAIL = 1024

    /** Headroom to reserve on a route whose window is larger than [MAX_CONTEXT_TOKENS]. */
    fun headroomFor(window: Long?): Long? =
        if (window == null || window <= MAX_CONTEXT_TOKENS) null else window - MAX_CONTEXT_TOKENS

    /** The window this app tells the engine and shows in the composer ring: never above the cap. */
    fun cap(window: Long): Long = minOf(window, MAX_CONTEXT_TOKENS)
}
