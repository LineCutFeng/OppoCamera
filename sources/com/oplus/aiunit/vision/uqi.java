package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.gxc;
import com.oplus.aiunit.vision.pqi;
import com.oplus.aiunit.vision.prk;
import com.oplus.gallery.basebiz.R$string;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RenameAlbumOperation.kt */
/* loaded from: classes8.dex */
public final class uqi extends gxc<Unit> {
    public WeakReference<Context> i;
    public String j;
    public String k;
    public String l;
    public List<Integer> m = CollectionsKt.emptyList();
    public pqi n;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public uqi(HashMap hashMap, Function2 function2) {
        super(true, hashMap, function2, null);
        Intrinsics.checkNotNullParameter(hashMap, "paramMap");
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final Map<String, String> c() {
        HashMap hashMap = new HashMap();
        gm5 gm5 = gm5.f4648a;
        String str = this.k;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("targetAlbumName");
            str = null;
        }
        hashMap.put("target_album_set_name", gm5.a(str));
        return hashMap;
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final Pair<String, String> e() {
        return this.g;
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final String f() {
        return "rename_album";
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final boolean h() {
        WeakReference<Context> weakReference;
        Unit unit;
        Map<String, Object> map = this.b;
        Object obj = map.get("context_ref");
        String str = null;
        if (obj instanceof WeakReference) {
            weakReference = (WeakReference) obj;
        } else {
            weakReference = null;
        }
        if (weakReference != null) {
            this.i = weakReference;
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            gxc.m(this, "result_error_no_data", null, wv4.a("RenameAlbumOperation", "onCheckAndPrepare, fragmentRef = null", null, "failed_param_no_context", null), false, 10);
            return false;
        }
        Object obj2 = map.get("album_name");
        if (obj2 instanceof String) {
            str = (String) obj2;
        }
        if (str == null) {
            str = "";
        }
        this.j = str;
        Object obj3 = map.get("folder_path");
        Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.String");
        this.l = (String) obj3;
        Object obj4 = map.get("bucket_id");
        Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Int>");
        this.m = (List) obj4;
        return true;
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final void i(int i) {
        pqi pqi;
        prk prk;
        if (i == 1 && (pqi = this.n) != null && (prk = pqi.f8616a) != null) {
            prk.d();
        }
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.gxc
    public final Unit j() {
        Unit unit;
        String str;
        WeakReference<Context> weakReference = this.i;
        if (weakReference == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contextRef");
            weakReference = null;
        }
        Context context = weakReference.get();
        if (context != null) {
            tqi tqi = new tqi(this);
            String str2 = this.j;
            if (str2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("srcAlbumName");
                str2 = null;
            }
            String str3 = this.l;
            if (str3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("albumFolderPath");
                str3 = null;
            }
            pqi.a aVar = new pqi.a(str2, str3, this.m);
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(tqi, "editorListener");
            Intrinsics.checkNotNullParameter(aVar, "param");
            pqi pqi = new pqi();
            pqi.b = aVar;
            prk.a aVar2 = new prk.a();
            Intrinsics.checkNotNullParameter(context, "context");
            aVar2.b = context;
            aVar2.d(context.getString(R$string.base_rename_album));
            aVar2.c(context.getString(R$string.base_edit_text_hint));
            pqi.a aVar3 = pqi.b;
            if (aVar3 != null) {
                str = aVar3.f8617a;
            } else {
                str = null;
            }
            aVar2.b(str);
            aVar2.g = Integer.valueOf(R$string.base_album_rename_invalid_string);
            aVar2.f8660a = new sqi(pqi, tqi);
            prk a2 = aVar2.a();
            pqi.f8616a = a2;
            a2.c();
            this.n = pqi;
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            gxc.m(this, "result_error_no_data", null, new gxc.c("failed_param_no_context", null), false, 10);
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.fy2
    public final void cancel() {
    }
}
