package paxsport.retail.paxshop.data.repository

import paxsport.retail.paxshop.data.datastore.IUHKOnboardingPrefs
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

class IUHKOnboardingRepo(
    private val iuhkOnboardingStoreManager: IUHKOnboardingPrefs,
    private val coroutineDispatcher: CoroutineDispatcher,
) {

    fun observeOnboardingState(): Flow<Boolean?> {
        return iuhkOnboardingStoreManager.onboardedStateFlow
    }

    suspend fun setOnboardingState(state: Boolean) {
        withContext(coroutineDispatcher) {
            iuhkOnboardingStoreManager.setOnboardedState(state)
        }
    }
}