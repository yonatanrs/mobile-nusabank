package com.yonatan.nusabank.domain.usecase.transfer

import com.yonatan.nusabank.core.common.Resource
import com.yonatan.nusabank.domain.repository.TransferRepository
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertTrue
import org.junit.Test

class InquiryTransferUseCaseTest {
    private val repository = object : TransferRepository {
        override fun inquiryTransfer(sourceAccountNumber: String, destinationAccountNumber: String, bankCode: String, amount: Long, remark: String) = flowOf<Resource<com.yonatan.nusabank.domain.model.transfer.TransferInquiry>>(Resource.Error("not implemented"))
        override fun executeTransfer(inquiryId: String, pin: String) = flowOf<Resource<com.yonatan.nusabank.domain.model.transfer.TransferReceipt>>(Resource.Error("not implemented"))
    }

    @Test
    fun `amount below minimum returns error`() = runTest {
        val useCase = InquiryTransferUseCase(repository)
        val result = useCase("8840", "998877112200", "NUSA", 5_000, "test").first()
        assertTrue(result is Resource.Error)
    }
}
