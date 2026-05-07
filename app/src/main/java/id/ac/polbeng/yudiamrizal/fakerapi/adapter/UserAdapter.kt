package id.ac.polbeng.yudiamrizal.fakerapi.adapter
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import id.ac.polbeng.yudiamrizal.fakerapi.databinding.ItemUserBinding
import id.ac.polbeng.yudiamrizal.fakerapi.model.UserItem
import id.ac.polbeng.yudiamrizal.fakerapi.R
class UserAdapter :
    ListAdapter<UserItem, UserAdapter.MyViewHolder>(DIFF_CALLBACK) {

    //private lateinit var onItemClickCallback: OnItemClickCallback
    private var onItemClickCallback: OnItemClickCallback? = null

    interface OnItemClickCallback {
        fun onItemClicked(data: UserItem)
    }

    fun setOnItemClickCallback(callback: OnItemClickCallback) {
        this.onItemClickCallback = callback
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
        val binding = ItemUserBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return MyViewHolder(binding)
    }

    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
        val user = getItem(position)
        holder.bind(user)

        holder.itemView.setOnClickListener {
            onItemClickCallback?.onItemClicked(user)
        }
    }

    class MyViewHolder(val binding: ItemUserBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(user: UserItem) {
            binding.tvName.text = "${user.firstname} ${user.lastname}"
            binding.tvEmail.text = user.email
            binding.tvCity.text = user.address.city
            //contoh image dari api avatar
            //val testImage = "https://i.pravatar.cc/150?img=${user.id}"

         //   Glide.with(itemView.context)
           //     .load(testImage)
           //     .placeholder(R.drawable.ic_person)
           //     .error(R.drawable.ic_person)
          //      .into(binding.imgUser)

            val avatarUrl =
                "https://api.dicebear.com/7.x/adventurer/png?seed=${user.firstname}"

            Glide.with(itemView.context)
                .load(avatarUrl)
                .placeholder(R.drawable.ic_person)
                .error(R.drawable.ic_person)
                .fallback(R.drawable.ic_person)
                .into(binding.imgUser)
        }
    }

    companion object {
        val DIFF_CALLBACK = object : DiffUtil.ItemCallback<UserItem>() {
            override fun areItemsTheSame(oldItem: UserItem, newItem: UserItem) =
                oldItem.id == newItem.id

            override fun areContentsTheSame(oldItem: UserItem, newItem: UserItem) =
                oldItem == newItem
        }
    }
}