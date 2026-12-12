package com.tmplayer.data

import android.content.Context
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * TGPlex: crash reporting removed with the Sentry SDK. The feature was
 * already off (no DSN compiled in), so this stub keeps the call sites
 * compiling and does nothing: nothing is collected, nothing is sent.
 */
object CrashReports {

    /** No endpoint in this build, so nothing is ever offered to the viewer. */
    val available: Boolean = false

    enum class Question { Crash, NotResponding, NativeCrash }

    private val _pending = MutableStateFlow<Question?>(null)
    val pending: StateFlow<Question?> = _pending.asStateFlow()

    private val _holdShell = MutableStateFlow(false)
    val holdShell: StateFlow<Boolean> = _holdShell.asStateFlow()

    fun watch(context: Context) = Unit
    fun start(context: Context, enabled: Boolean) = Unit
    fun review(context: Context, enabled: Boolean) = Unit
    fun sendPending(context: Context) = Unit
    fun discardPending() = Unit
    fun stop() = Unit
    fun handled(error: Throwable) = Unit
    fun logLines(): List<String> = emptyList()
    fun reportStutter(facts: StutterReport.Facts): Boolean = false
    fun notePlayStarted(abi: String, decoder: String) = Unit
}
