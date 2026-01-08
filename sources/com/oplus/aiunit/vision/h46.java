package com.oplus.aiunit.vision;

import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwnerKt;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.settingpage.dev.DevActivity;
import com.oplus.gallery.standard_lib.baselist.view.BaseListViewHolder;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class h46 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4910a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ h46(int i, Object obj, Object obj2, Object obj3) {
        this.f4910a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.f4910a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (i) {
            case 0:
                i46 i46 = (i46) obj3;
                BaseListViewHolder baseListViewHolder = (BaseListViewHolder) obj2;
                AlbumViewData albumViewData = (AlbumViewData) obj;
                Intrinsics.checkNotNullParameter(i46, "this$0");
                Intrinsics.checkNotNullParameter(baseListViewHolder, "$itemViewHolder");
                int bindingAdapterPosition = baseListViewHolder.getBindingAdapterPosition();
                i46.getClass();
                if (albumViewData != null && !e8k.g()) {
                    i46.s.invoke(Integer.valueOf(bindingAdapterPosition), albumViewData);
                    return;
                }
                return;
            default:
                DevActivity devActivity = (DevActivity) obj3;
                TextView textView = (TextView) obj2;
                Button button = (Button) obj;
                int i2 = DevActivity.B;
                Intrinsics.checkNotNullParameter(devActivity, "this$0");
                Intrinsics.checkNotNull(textView);
                Intrinsics.checkNotNull(button);
                if (!devActivity.A) {
                    devActivity.A = true;
                    Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(devActivity), Dispatchers.getIO(), null, new jh5(textView, button, devActivity, null), 2, null);
                    return;
                }
                return;
        }
    }
}
