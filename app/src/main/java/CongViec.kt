package com.ute.quanlycongviec

import java.io.Serializable

data class CongViec(
    var maCongViec: String = "CV01",
    var tenCongViec: String,
    var moTa: String,
    var trangThai: Boolean = false
) : Serializable {

    fun laDaHoanThanh(): Boolean {
        return trangThai
    }

    fun layThongTinCongViec(): String {
        val chuoiTrangThai = if (laDaHoanThanh()) "Đã hoàn thành" else "Chưa hoàn thành"
        return "Mã: $maCongViec | Công việc: $tenCongViec | Trạng thái: $chuoiTrangThai\nMô tả: $moTa"
    }
}