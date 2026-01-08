package com.oplus.aiunit.vision;

import android.graphics.Rect;
import com.oplus.aiunit.vision.y11;
import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import com.oplus.tbluniformeditor.plugins.ipufilter.bean.BasicToneSourceImpl;
import com.oplus.tbluniformeditor.plugins.ipufilter.data.Const;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: FilterVM.kt */
@SourceDebugExtension({"SMAP\nFilterVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FilterVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/filter/FilterVM$doEffect$1$foo$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1379:1\n1#2:1380\n*E\n"})
/* loaded from: classes10.dex */
public final class k18 extends Lambda implements Function1<e4a, Unit> {
    final /* synthetic */ AvEffect.n $arg;
    final /* synthetic */ g18 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public k18(AvEffect.n nVar, g18 g18) {
        super(1);
        this.$arg = nVar;
        this.this$0 = g18;
    }

    public final void invoke(e4a e4a) {
        Intrinsics.checkNotNullParameter(e4a, "$this$null");
        String str = xy7.f12325a.get(this.$arg.f14116a);
        if (str == null) {
            str = this.$arg.f14116a;
        }
        e4a.a(str, Constants.GLOBAL_KEY_EXECUTE_COMMAND);
        e4a.a(Float.valueOf(1.0f), this.$arg.b);
        e4a.a(Integer.valueOf(this.this$0.o.n), Const.SOFT_LIGHT_TYPE);
        Float f = this.this$0.o.q;
        if (f != null) {
            e4a.a(Float.valueOf(f.floatValue()), Const.COLOR_TEMPERATURE);
        }
        Float f2 = this.this$0.o.r;
        if (f2 != null) {
            e4a.a(Float.valueOf(f2.floatValue()), Const.LUX_INDEX);
        }
        Float f3 = this.this$0.o.s;
        if (f3 != null) {
            e4a.a(Float.valueOf(f3.floatValue()), Const.FILTER_SATURATION);
        }
        xpa xpa = this.this$0.c;
        Rect[] rectArr = xpa != null ? (Rect[]) han.b(xpa, "FilterVM/ThumbnailImageFaceInfo") : null;
        if (rectArr != null) {
            e4a.a(rectArr, Const.FACE_LIST);
        }
        e4a.a(y11.e.a(), "meicam_licence_file_path");
        e4a.a(Boolean.FALSE, "should_cached_for_user");
        hz1 q = this.this$0.q();
        if (q != null) {
            cz1 cz1 = q.f5282a;
            e4a.a(Float.valueOf(cz1.f3052a), BasicToneSourceImpl.BASIC_TONE_KEY_VERSION);
            e4a.a(Boolean.valueOf(cz1.b), BasicToneSourceImpl.BASIC_TONE_KEY_VIG_ENABLE);
            e4a.a(cz1.c, BasicToneSourceImpl.BASIC_TONE_KEY_DITHER_TABLE);
            e4a.a(Float.valueOf(cz1.d), BasicToneSourceImpl.BASIC_TONE_KEY_STR);
            e4a.a(Float.valueOf(cz1.e), BasicToneSourceImpl.BASIC_TONE_KEY_DVIG);
            e4a.a(Integer.valueOf(cz1.f), BasicToneSourceImpl.BASIC_TONE_KEY_MAX_VALUE_IN);
            e4a.a(Boolean.valueOf(cz1.g), BasicToneSourceImpl.BASIC_TONE_KEY_TUNE_LUT_ENABLE);
            e4a.a(Integer.valueOf(q.d), BasicToneSourceImpl.BASIC_TONE_KEY_DITHER_TABLE_WIDTH);
            e4a.a(Integer.valueOf(q.e), BasicToneSourceImpl.BASIC_TONE_KEY_DITHER_TABLE_HEIGHT);
            e4a.a(Integer.valueOf(q.f), BasicToneSourceImpl.BASIC_TONE_KEY_VIG_TABLE_WIDTH);
            e4a.a(Integer.valueOf(q.g), BasicToneSourceImpl.BASIC_TONE_KEY_VIG_TABLE_HEIGHT);
            float[] fArr = q.b;
            if (fArr != null) {
                e4a.a(fArr, BasicToneSourceImpl.BASIC_TONE_KEY_VIG_TABLE);
            }
            byte[] bArr = q.c;
            if (bArr != null) {
                e4a.a(bArr, BasicToneSourceImpl.BASIC_TONE_KEY_LMT_LUT_TABLE);
            }
        }
        kg8.e("FilterVM", "[doEffect] faceList: " + rectArr, null);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(e4a e4a) {
        invoke(e4a);
        return Unit.INSTANCE;
    }
}
