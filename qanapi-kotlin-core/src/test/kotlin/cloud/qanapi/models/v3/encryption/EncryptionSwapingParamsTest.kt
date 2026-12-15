// File generated from our OpenAPI spec by Stainless.

package cloud.qanapi.models.v3.encryption

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class EncryptionSwapingParamsTest {

    @Test
    fun create() {
        EncryptionSwapingParams.builder()
            .proxy("proxy")
            .targetProxy("targetProxy")
            .data(
                listOf(
                    "qanapi:MQ:MDFreWVwc2hkMjE2d2N2dHlyZ3NtbXR0M2M:Un9XLlZVXEhQVK/+MiOAiw:\$",
                    "qanapi:MQ:MDFreWVwc2hkOTUwMTkwejUya3I5eHM4OGI:F9ArUSbZ9qrfjX7zN+Fk/Q:\$",
                    "qanapi:not-a-valid-encrypted-string",
                )
            )
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            EncryptionSwapingParams.builder()
                .proxy("proxy")
                .targetProxy("targetProxy")
                .data(
                    listOf(
                        "qanapi:MQ:MDFreWVwc2hkMjE2d2N2dHlyZ3NtbXR0M2M:Un9XLlZVXEhQVK/+MiOAiw:\$",
                        "qanapi:MQ:MDFreWVwc2hkOTUwMTkwejUya3I5eHM4OGI:F9ArUSbZ9qrfjX7zN+Fk/Q:\$",
                        "qanapi:not-a-valid-encrypted-string",
                    )
                )
                .build()

        assertThat(params._pathParam(0)).isEqualTo("proxy")
        assertThat(params._pathParam(1)).isEqualTo("targetProxy")
        // out-of-bound path param
        assertThat(params._pathParam(2)).isEqualTo("")
    }

    @Test
    fun body() {
        val params =
            EncryptionSwapingParams.builder()
                .proxy("proxy")
                .targetProxy("targetProxy")
                .data(
                    listOf(
                        "qanapi:MQ:MDFreWVwc2hkMjE2d2N2dHlyZ3NtbXR0M2M:Un9XLlZVXEhQVK/+MiOAiw:\$",
                        "qanapi:MQ:MDFreWVwc2hkOTUwMTkwejUya3I5eHM4OGI:F9ArUSbZ9qrfjX7zN+Fk/Q:\$",
                        "qanapi:not-a-valid-encrypted-string",
                    )
                )
                .build()

        val body = params._body()

        assertThat(body.data())
            .containsExactly(
                "qanapi:MQ:MDFreWVwc2hkMjE2d2N2dHlyZ3NtbXR0M2M:Un9XLlZVXEhQVK/+MiOAiw:\$",
                "qanapi:MQ:MDFreWVwc2hkOTUwMTkwejUya3I5eHM4OGI:F9ArUSbZ9qrfjX7zN+Fk/Q:\$",
                "qanapi:not-a-valid-encrypted-string",
            )
    }
}
