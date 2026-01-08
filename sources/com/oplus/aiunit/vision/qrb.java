package com.oplus.aiunit.vision;

import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LnSResultShareOperation.kt */
/* loaded from: classes8.dex */
public final class qrb extends gxc<Unit> {
    public WeakReference<BaseFragment> i;
    public Uri j;
    public String k;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qrb(HashMap hashMap, Function2 function2) {
        super(true, hashMap, function2, null);
        Intrinsics.checkNotNullParameter(hashMap, "paramMap");
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final Map<String, String> c() {
        return null;
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final Pair<String, String> e() {
        return this.g;
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final String f() {
        return "default_null";
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final boolean h() {
        Object obj;
        WeakReference<BaseFragment> weakReference;
        Object obj2;
        Uri uri;
        Map<String, Object> map = this.b;
        try {
            Result.Companion companion = Result.Companion;
            Object obj3 = map.get("action_lns_share_fragment_ref");
            String str = null;
            if (obj3 instanceof WeakReference) {
                weakReference = (WeakReference) obj3;
            } else {
                weakReference = null;
            }
            if (weakReference == null) {
                kg8.K("LnSResultShareOperation", "[onCheckAndPrepare], can't share because fragmentRef is null", null);
                gxc.m(this, "result_failed", null, null, true, 6);
                obj2 = Boolean.FALSE;
            } else {
                this.i = weakReference;
                Object obj4 = map.get("action_lns_share_file_uri");
                if (obj4 instanceof Uri) {
                    uri = (Uri) obj4;
                } else {
                    uri = null;
                }
                this.j = uri;
                Object obj5 = map.get("action_lns_share_mine_type");
                if (obj5 instanceof String) {
                    str = (String) obj5;
                }
                this.k = str;
                obj2 = Unit.INSTANCE;
            }
            obj = Result.m99constructorimpl(obj2);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r2 = Result.m102exceptionOrNullimpl(obj);
        if (r2 != null) {
            gxc.m(this, "result_failed", null, null, true, 6);
            kg8.o("LnSResultShareOperation", "[onCheckAndPrepare] can't share because parse params error", r2);
        }
        return Result.m106isSuccessimpl(obj);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.gxc
    public final Unit j() {
        BaseFragment baseFragment;
        Context context;
        WeakReference<BaseFragment> weakReference = this.i;
        if (weakReference == null || (baseFragment = weakReference.get()) == null || (context = baseFragment.getContext()) == null) {
            kg8.o("LnSResultShareOperation", "[onRun], can't share because context is null", null);
            gxc.m(this, "result_failed", null, null, true, 6);
        } else {
            Uri uri = this.j;
            if (uri == null) {
                kg8.o("LnSResultShareOperation", "[onRun] can't share because fileUri is null", null);
                gxc.m(this, "result_failed", null, null, true, 6);
            } else {
                Intent intent = new Intent("android.intent.action.SEND");
                intent.setType(this.k);
                intent.putExtra("android.intent.extra.STREAM", uri);
                intent.setClipData(ClipData.newUri(context.getContentResolver(), "GalleryShare", uri));
                intent.addFlags(1);
                context.startActivity(Intent.createChooser(intent, context.getString(R$string.picture3d_share)));
                gxc.m(this, "result_success", null, null, false, 14);
            }
        }
        return Unit.INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.fy2
    public final void cancel() {
    }
}
