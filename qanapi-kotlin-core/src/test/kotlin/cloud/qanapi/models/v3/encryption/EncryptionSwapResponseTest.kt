// File generated from our OpenAPI spec by Stainless.

package cloud.qanapi.models.v3.encryption

import cloud.qanapi.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class EncryptionSwapResponseTest {

    @Test
    fun create() {
        val encryptionSwapResponse =
            EncryptionSwapResponse.builder()
                .addData("string")
                .addError(
                    EncryptionSwapResponse.Error.builder().index(0L).message("message").build()
                )
                .build()

        assertThat(encryptionSwapResponse.data()).containsExactly("string")
        assertThat(encryptionSwapResponse.errors())
            .containsExactly(
                EncryptionSwapResponse.Error.builder().index(0L).message("message").build()
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val encryptionSwapResponse =
            EncryptionSwapResponse.builder()
                .addData("string")
                .addError(
                    EncryptionSwapResponse.Error.builder().index(0L).message("message").build()
                )
                .build()

        val roundtrippedEncryptionSwapResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(encryptionSwapResponse),
                jacksonTypeRef<EncryptionSwapResponse>(),
            )

        assertThat(roundtrippedEncryptionSwapResponse).isEqualTo(encryptionSwapResponse)
    }
}
