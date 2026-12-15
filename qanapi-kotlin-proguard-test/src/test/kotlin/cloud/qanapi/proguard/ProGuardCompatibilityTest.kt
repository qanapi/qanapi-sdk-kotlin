// File generated from our OpenAPI spec by Stainless.

package cloud.qanapi.proguard

import cloud.qanapi.client.okhttp.QanapiOkHttpClient
import cloud.qanapi.core.jsonMapper
import cloud.qanapi.models.v3.encryption.EncryptionSwapResponse
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import kotlin.reflect.full.memberFunctions
import kotlin.reflect.jvm.javaMethod
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ProGuardCompatibilityTest {

    companion object {

        @JvmStatic
        fun main(args: Array<String>) {
            // To debug that we're using the right JAR.
            val jarPath = this::class.java.getProtectionDomain().codeSource.location
            println("JAR being used: $jarPath")

            // We have to manually run the test methods instead of using the JUnit runner because it
            // seems impossible to get working with R8.
            val test = ProGuardCompatibilityTest()
            test::class
                .memberFunctions
                .asSequence()
                .filter { function ->
                    function.javaMethod?.isAnnotationPresent(Test::class.java) == true
                }
                .forEach { it.call(test) }
        }
    }

    @Test
    fun proguardRules() {
        val rulesFile =
            javaClass.classLoader.getResourceAsStream("META-INF/proguard/qanapi-kotlin-core.pro")

        assertThat(rulesFile).isNotNull()
    }

    @Test
    fun client() {
        val client =
            QanapiOkHttpClient.builder().apiKey("My API Key").subdomain("My-Subdomain").build()

        assertThat(client).isNotNull()
        assertThat(client.v3()).isNotNull()
    }

    @Test
    fun encryptionSwapResponseRoundtrip() {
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
