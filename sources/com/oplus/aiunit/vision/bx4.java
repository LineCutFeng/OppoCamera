package com.oplus.aiunit.vision;

import android.app.Activity;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import com.oplus.aiunit.vision.prk;
import com.oplus.gallery.basebiz.R$string;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;

/* compiled from: CreateAlbumHelper.java */
/* loaded from: classes8.dex */
public final class bx4 {

    /* renamed from: a  reason: collision with root package name */
    public final Activity f2571a;
    public String b;
    public prk c;
    public final b d;
    public final a e = new a();

    /* compiled from: CreateAlbumHelper.java */
    /* loaded from: classes8.dex */
    public class a implements prk.b {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.prk.b
        public final void a() {
            bx4 bx4 = bx4.this;
            b bVar = bx4.d;
            if (bVar != null) {
                bVar.a();
            }
            prk prk = bx4.c;
            if (prk != null) {
                prk.a();
                bx4.c = null;
            }
        }

        @Override // com.oplus.aiunit.vision.prk.b
        public final void b(String str) {
            BuildersKt.launch(y41.f12395a, Dispatchers.getIO(), CoroutineStart.DEFAULT, new zw4(this, str));
        }
    }

    /* compiled from: CreateAlbumHelper.java */
    /* loaded from: classes8.dex */
    public interface b {
        void a();

        void b(String str, @Nullable String str2);
    }

    public bx4(FragmentActivity fragmentActivity, b bVar) {
        this.f2571a = fragmentActivity;
        this.d = bVar;
    }

    public final void a() {
        if (this.c == null) {
            prk.a aVar = new prk.a();
            Activity activity = this.f2571a;
            Intrinsics.checkNotNullParameter(activity, "context");
            aVar.b = activity;
            aVar.d(activity.getString(R$string.model_create_local_album));
            aVar.c(activity.getString(R$string.base_edit_text_hint));
            aVar.g = Integer.valueOf(R$string.common_create_album_invalid_string);
            aVar.f8660a = this.e;
            prk a2 = aVar.a();
            this.c = a2;
            a2.c();
        }
    }
}
