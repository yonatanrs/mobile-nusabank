package com.yonatan.nusabank.core.network

import com.yonatan.nusabank.core.common.AppDispatchers
import com.yonatan.nusabank.core.common.Resource
import kotlinx.coroutines.withContext
import retrofit2.HttpException
import java.io.IOException
import java.net.SocketTimeoutException

suspend inline fun <T> safeApiCall(
    dispatchers: AppDispatchers,
    crossinline apiCall: suspend () -> T
): Resource<T> = withContext(dispatchers.io) {
    try {
        Resource.Success(apiCall())
    } catch (e: HttpException) {
        Resource.Error(message = e.toBankingMessage(), code = e.code())
    } catch (e: SocketTimeoutException) {
        Resource.Error("Koneksi terlalu lama. Silakan coba lagi.")
    } catch (e: IOException) {
        Resource.Error("Tidak ada koneksi internet. Data terakhir akan tetap ditampilkan jika tersedia.")
    } catch (e: Exception) {
        Resource.Error(e.message ?: "Terjadi kendala tidak diketahui.")
    }
}

fun HttpException.toBankingMessage(): String = when (code()) {
    400 -> "Request tidak valid. Periksa kembali data Anda."
    401 -> "Sesi Anda berakhir. Silakan login kembali."
    403 -> "Akses ditolak untuk transaksi ini."
    404 -> "Data tidak ditemukan."
    409 -> "Transaksi tidak dapat diproses karena konflik data."
    422 -> "Validasi gagal. Pastikan data transfer sudah benar."
    429 -> "Terlalu banyak percobaan. Coba beberapa saat lagi."
    500 -> "Layanan sedang mengalami gangguan. Coba beberapa saat lagi."
    else -> "Terjadi gangguan pada layanan."
}
