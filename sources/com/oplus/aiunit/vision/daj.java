package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.gallery.business_lib.api.IEditorAiDM;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import com.oplus.gallery.foundation.util.storage.StorageLimitHelper;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: SaveAsStickerOperation.kt */
/* loaded from: classes8.dex */
public final class daj extends gxc<Unit> {
    public Bitmap i;

    /* compiled from: SaveAsStickerOperation.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function2<Bitmap, String, Unit> {
        final /* synthetic */ Ref.BooleanRef $checkedAndPrepared;
        final /* synthetic */ int $rotate;
        final /* synthetic */ daj $this_runCatching;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(daj daj, int i, Ref.BooleanRef booleanRef) {
            super(2);
            this.$this_runCatching = daj;
            this.$rotate = i;
            this.$checkedAndPrepared = booleanRef;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap, String str) {
            invoke(bitmap, str);
            return Unit.INSTANCE;
        }

        public final void invoke(Bitmap bitmap, String str) {
            Unit unit;
            if (bitmap != null) {
                daj daj = this.$this_runCatching;
                int i = this.$rotate;
                Ref.BooleanRef booleanRef = this.$checkedAndPrepared;
                daj.i = w52.B(bitmap, i, bitmap.getConfig(), true);
                booleanRef.element = true;
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                daj daj2 = this.$this_runCatching;
                Ref.BooleanRef booleanRef2 = this.$checkedAndPrepared;
                daj2.getClass();
                if (Intrinsics.areEqual(str, "saveAsStickerFailReason.overRatio")) {
                    HashMap hashMap = new HashMap();
                    hashMap.put("saveAsStickerFailReason.requestKey", "saveAsStickerFailReason.overRatio");
                    Unit unit2 = Unit.INSTANCE;
                    gxc.m(daj2, "result_cancel", hashMap, null, false, 12);
                } else if (Intrinsics.areEqual(str, "saveAsStickerFailReason.noSpace")) {
                    HashMap hashMap2 = new HashMap();
                    hashMap2.put("saveAsStickerFailReason.requestKey", "saveAsStickerFailReason.noSpace");
                    Unit unit3 = Unit.INSTANCE;
                    gxc.m(daj2, "result_cancel", hashMap2, null, false, 12);
                } else {
                    kg8.P("SaveAsStickerOperation", null, faj.INSTANCE, 2);
                    gxc.m(daj2, "result_failed", null, null, false, 14);
                }
                booleanRef2.element = false;
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public daj(HashMap hashMap, Function2 function2) {
        super(false, hashMap, function2, null);
        Intrinsics.checkNotNullParameter(hashMap, "paramMap");
    }

    public static void n(Bitmap bitmap, a aVar) {
        boolean z;
        if (bitmap == null) {
            aVar.invoke((a) null, (Object) null);
            return;
        }
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        if (oya.d(bitmap.getWidth(), bitmap.getHeight()) > 10.0f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            aVar.invoke((a) null, "saveAsStickerFailReason.overRatio");
            return;
        }
        float max = 2156.0f / ((float) Math.max(bitmap.getWidth(), bitmap.getHeight()));
        if (((double) max) < 1.0d) {
            bitmap = w52.u(bitmap, null, max, true);
        }
        if (bitmap != null && !StorageLimitHelper.f(OplusEnvironment.StorageType.PHONE_STORAGE, (long) bitmap.getAllocationByteCount())) {
            aVar.invoke((a) null, "saveAsStickerFailReason.noSpace");
        }
        aVar.invoke((a) bitmap, (Bitmap) null);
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
        String str;
        Bitmap bitmap;
        int i;
        Map<String, Object> map = this.b;
        IEditorAiDM iEditorAiDM = (IEditorAiDM) u6j.b.b(IEditorAiDM.class, ga5.f4494a);
        Context context = zt4.f13129a;
        Integer num = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        if (iEditorAiDM.a(context) >= 300) {
            HashMap hashMap = new HashMap();
            hashMap.put("saveAsStickerFailReason.requestKey", "saveAsStickerFailReason.overQuantityLimit");
            Unit unit = Unit.INSTANCE;
            gxc.m(this, "result_cancel", hashMap, null, false, 12);
            return false;
        }
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        try {
            Result.Companion companion = Result.Companion;
            Object obj2 = map.get("action_save_to_sticker_file_path");
            if (obj2 instanceof String) {
                str = (String) obj2;
            } else {
                str = null;
            }
            if (str == null || (bitmap = p42.a(2156, 2156, str)) == null) {
                kg8.K("SaveAsStickerOperation", "[onRun] fileUri is null.may be from lns", null);
                Object obj3 = map.get("action_save_to_sticker_bitmap");
                if (obj3 instanceof Bitmap) {
                    bitmap = (Bitmap) obj3;
                } else {
                    bitmap = null;
                }
            }
            this.i = bitmap;
            Object obj4 = map.get("action_save_to_sticker_bitmap_rotate");
            if (obj4 instanceof Integer) {
                num = (Integer) obj4;
            }
            if (num != null) {
                i = num.intValue();
            } else {
                i = 0;
            }
            n(this.i, new a(this, i, booleanRef));
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(obj);
        if (r1 != null) {
            gxc.m(this, "result_failed", null, null, true, 6);
            kg8.o("SaveAsStickerOperation", "[onCheckAndPrepare] can't share because parse params error", r1);
            booleanRef.element = false;
        }
        return booleanRef.element;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.gxc
    public final Unit j() {
        Object obj;
        String str;
        Object obj2;
        Bitmap bitmap = this.i;
        if (bitmap != null) {
            eaj eaj = new eaj(this);
            try {
                Result.Companion companion = Result.Companion;
                str = (String) j21.e.getValue();
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            if (!pv7.s(str)) {
                kg8.u("SaveAsStickerOperation", null, gaj.INSTANCE, 2);
                eaj.invoke((eaj) Boolean.FALSE, (Boolean) null);
            } else {
                tt7 a2 = l52.a(bitmap, bitmap.getColorSpace(), new tt7(str, UUID.randomUUID().toString() + ".png"), Bitmap.CompressFormat.PNG, 100);
                if (a2 != null) {
                    eaj.invoke((eaj) Boolean.valueOf(a2.e()), (Boolean) a2);
                    obj2 = a2;
                } else {
                    kg8.u("SaveAsStickerOperation", null, new haj(bitmap), 2);
                    eaj.invoke((eaj) Boolean.FALSE, (Boolean) null);
                    obj2 = Unit.INSTANCE;
                }
                obj = Result.m99constructorimpl(obj2);
                Throwable r0 = Result.m102exceptionOrNullimpl(obj);
                if (r0 != null) {
                    kg8.q("SaveAsStickerOperation", r0, iaj.INSTANCE);
                    eaj.invoke((eaj) Boolean.FALSE, (Boolean) null);
                }
            }
        }
        return Unit.INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.fy2
    public final void cancel() {
    }
}
