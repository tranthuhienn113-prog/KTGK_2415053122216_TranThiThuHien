package com.example.ktck_thuhien2216
import android.widget.TextView
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
class DonHangAdapter(
    val ds: List<DonHang>,
    val chon: (DonHang) -> Unit
) : RecyclerView.Adapter<DonHangAdapter.VH> () {
    class VH(val txt: TextView) :
            RecyclerView.ViewHolder (txt)

    override fun onCreateViewHolder(p: ViewGroup, t: Int): VH {
        return VH(TextView(p.context) .apply {
            textSize = 18f
            setPadding (16, 24, 16, 24)
        })
        override fun getItemCount() = ds.size
        override fun onBindViewHolder(h: VH, p: Int) {
            val d = ds[p]
            h.txt.text = "${d.maDon_2216} - ${d.tenKhach_216} - ${d.soLuong_2216} ly - ${d.soLuong_2216 * 10000}đ"
            h.txt.setOnClickListener { chon(d) }
        }
    }