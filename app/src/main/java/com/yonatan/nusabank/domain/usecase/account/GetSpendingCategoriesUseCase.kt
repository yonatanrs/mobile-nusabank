package com.yonatan.nusabank.domain.usecase.account

import com.yonatan.nusabank.domain.repository.AccountRepository
import javax.inject.Inject

class GetSpendingCategoriesUseCase @Inject constructor(
    private val repository: AccountRepository
) {
    operator fun invoke() = repository.getSpendingCategories()
}
