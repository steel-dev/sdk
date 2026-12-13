package dev.steel.api.models.sessions

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import dev.steel.api.core.ExcludeMissing
import dev.steel.api.core.JsonField
import dev.steel.api.core.JsonMissing
import dev.steel.api.core.JsonValue
import dev.steel.api.core.checkRequired
import dev.steel.api.errors.SteelInvalidDataException
import java.util.Collections
import java.util.Objects

/** Read-only access to a running session's live video */
class SessionLiveStreamResponse
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val token: JsonField<String>,
    private val expiresAt: JsonField<String>,
    private val sessionId: JsonField<String>,
    private val whepUrl: JsonField<String>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("token") @ExcludeMissing token: JsonField<String> = JsonMissing.of(),
        @JsonProperty("expiresAt") @ExcludeMissing expiresAt: JsonField<String> = JsonMissing.of(),
        @JsonProperty("sessionId") @ExcludeMissing sessionId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("whepUrl") @ExcludeMissing whepUrl: JsonField<String> = JsonMissing.of(),
    ) : this(token, expiresAt, sessionId, whepUrl, mutableMapOf())

    /** View-only token for the WHEP endpoint. It can't send input or fetch Steel's ICE servers. */
    fun token(): String = token.getRequired("token")

    /**
     * When the token expires (ISO 8601). A stream that is already connected keeps playing after
     * this time. Call the endpoint again for a new token.
     */
    fun expiresAt(): String = expiresAt.getRequired("expiresAt")

    /** Session ID */
    fun sessionId(): String = sessionId.getRequired("sessionId")

    /**
     * WHEP endpoint for the session's live video. POST an SDP offer here with the token as a Bearer
     * token to receive the stream.
     */
    fun whepUrl(): String = whepUrl.getRequired("whepUrl")

    @JsonProperty("token") @ExcludeMissing fun _token(): JsonField<String> = token

    @JsonProperty("expiresAt") @ExcludeMissing fun _expiresAt(): JsonField<String> = expiresAt

    @JsonProperty("sessionId") @ExcludeMissing fun _sessionId(): JsonField<String> = sessionId

    @JsonProperty("whepUrl") @ExcludeMissing fun _whepUrl(): JsonField<String> = whepUrl

    @JsonAnySetter
    private fun putAdditionalProperty(key: String, value: JsonValue) {
        additionalProperties.put(key, value)
    }

    @JsonAnyGetter
    @ExcludeMissing
    fun _additionalProperties(): Map<String, JsonValue> =
        Collections.unmodifiableMap(additionalProperties)

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [SessionLiveStreamResponse].
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [SessionLiveStreamResponse]. */
    class Builder internal constructor() {

        private var token: JsonField<String>? = null
        private var expiresAt: JsonField<String>? = null
        private var sessionId: JsonField<String>? = null
        private var whepUrl: JsonField<String>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(sessionLiveStreamResponse: SessionLiveStreamResponse) = apply {
            this.token = sessionLiveStreamResponse.token
            this.expiresAt = sessionLiveStreamResponse.expiresAt
            this.sessionId = sessionLiveStreamResponse.sessionId
            this.whepUrl = sessionLiveStreamResponse.whepUrl
            this.additionalProperties =
                sessionLiveStreamResponse.additionalProperties.toMutableMap()
        }

        /**
         * View-only token for the WHEP endpoint. It can't send input or fetch Steel's ICE servers.
         */
        fun token(token: String) = token(JsonField.of(token))

        /**
         * View-only token for the WHEP endpoint. It can't send input or fetch Steel's ICE servers.
         */
        fun token(token: JsonField<String>) = apply { this.token = token }

        /**
         * When the token expires (ISO 8601). A stream that is already connected keeps playing after
         * this time. Call the endpoint again for a new token.
         */
        fun expiresAt(expiresAt: String) = expiresAt(JsonField.of(expiresAt))

        /**
         * When the token expires (ISO 8601). A stream that is already connected keeps playing after
         * this time. Call the endpoint again for a new token.
         */
        fun expiresAt(expiresAt: JsonField<String>) = apply { this.expiresAt = expiresAt }

        /** Session ID */
        fun sessionId(sessionId: String) = sessionId(JsonField.of(sessionId))

        /** Session ID */
        fun sessionId(sessionId: JsonField<String>) = apply { this.sessionId = sessionId }

        /**
         * WHEP endpoint for the session's live video. POST an SDP offer here with the token as a
         * Bearer token to receive the stream.
         */
        fun whepUrl(whepUrl: String) = whepUrl(JsonField.of(whepUrl))

        /**
         * WHEP endpoint for the session's live video. POST an SDP offer here with the token as a
         * Bearer token to receive the stream.
         */
        fun whepUrl(whepUrl: JsonField<String>) = apply { this.whepUrl = whepUrl }

        fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
            this.additionalProperties.clear()
            putAllAdditionalProperties(additionalProperties)
        }

        fun putAdditionalProperty(key: String, value: JsonValue) = apply {
            additionalProperties.put(key, value)
        }

        fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
            this.additionalProperties.putAll(additionalProperties)
        }

        fun removeAdditionalProperty(key: String) = apply { additionalProperties.remove(key) }

        fun removeAllAdditionalProperties(keys: Set<String>) = apply {
            keys.forEach(::removeAdditionalProperty)
        }

        fun build(): SessionLiveStreamResponse =
            SessionLiveStreamResponse(
                checkRequired("token", token),
                checkRequired("expiresAt", expiresAt),
                checkRequired("sessionId", sessionId),
                checkRequired("whepUrl", whepUrl),
                additionalProperties.toMutableMap(),
            )
    }

    fun isValid(): Boolean =
        try {
            validate()
            true
        } catch (e: SteelInvalidDataException) {
            false
        }

    private var validated: Boolean = false

    fun validate(): SessionLiveStreamResponse = apply {
        if (validated) {
            return@apply
        }

        token()
        expiresAt()
        sessionId()
        whepUrl()
        validated = true
    }

    @JvmSynthetic
    internal fun validity(): Int =
        (if (token.asKnown().isPresent) 1 else 0) +
            (if (expiresAt.asKnown().isPresent) 1 else 0) +
            (if (sessionId.asKnown().isPresent) 1 else 0) +
            (if (whepUrl.asKnown().isPresent) 1 else 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is SessionLiveStreamResponse &&
            this.token == other.token &&
            this.expiresAt == other.expiresAt &&
            this.sessionId == other.sessionId &&
            this.whepUrl == other.whepUrl &&
            this.additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(token, expiresAt, sessionId, whepUrl, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "SessionLiveStreamResponse{token=$token, expiresAt=$expiresAt, sessionId=$sessionId, whepUrl=$whepUrl, additionalProperties=$additionalProperties}"
}
