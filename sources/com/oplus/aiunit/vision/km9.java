package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import com.oplus.aiunit.vision.cbj;
import com.oplus.aiunit.vision.gxc;
import com.oplus.aiunit.vision.km9;
import com.oplus.aiunit.vision.rc5;
import com.oplus.gallery.basebiz.R$string;
import java.util.LinkedHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: HEIFImageTransformOperation.kt */
/* loaded from: classes8.dex */
public final class km9 implements cbj.c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ mm9 f6381a;

    /* compiled from: HEIFImageTransformOperation.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<fcb, Unit> {
        final /* synthetic */ fue $albumPath;
        final /* synthetic */ String $filePath;
        final /* synthetic */ Uri $result;
        final /* synthetic */ mm9 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(mm9 mm9, String str, Uri uri, fue fue) {
            super(1);
            this.this$0 = mm9;
            this.$filePath = str;
            this.$result = uri;
            this.$albumPath = fue;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(fcb fcb) {
            invoke(fcb);
            return Unit.INSTANCE;
        }

        public final void invoke(fcb fcb) {
            Object obj;
            Intrinsics.checkNotNullParameter(fcb, "it");
            mm9 mm9 = this.this$0;
            String str = this.$filePath;
            Uri uri = this.$result;
            String fue = this.$albumPath.toString();
            Intrinsics.checkNotNullExpressionValue(fue, "toString(...)");
            mm9.getClass();
            try {
                Result.Companion companion = Result.Companion;
                tt7 tt7 = new tt7(fue, str);
                rc5.a aVar = new rc5.a();
                aVar.f9367a = tt7;
                aVar.c = uri;
                aVar.b = Boolean.FALSE;
                rc5 rc5 = new rc5(aVar);
                ut7 j = ut7.j();
                Context context = zt4.f13129a;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                if (!j.d(context, rc5)) {
                    kg8.e("HEIFImageTransformOperation", "deleteSavedImageIfNeed, delete file failed. mediaFile = " + tt7, null);
                }
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r5 = Result.m102exceptionOrNullimpl(obj);
            if (r5 != null) {
                kg8.K("HEIFImageTransformOperation", "deleteSavedVideoIfNeed, Exception:", r5);
            }
        }
    }

    public km9(mm9 mm9) {
        this.f6381a = mm9;
    }

    @Override // com.oplus.aiunit.vision.cbj.c
    public final void a(int i) {
        t3c.a().post(new im9(i, 0, this.f6381a));
    }

    @Override // com.oplus.aiunit.vision.cbj.c
    public final void b(Uri uri, fue fue, fue fue2, String str) {
        Intrinsics.checkNotNullParameter(uri, "result");
        Intrinsics.checkNotNullParameter(fue, "itemPath");
        Intrinsics.checkNotNullParameter(fue2, "albumPath");
        Intrinsics.checkNotNullParameter(str, "filePath");
        t3c.a().postDelayed(new Runnable(uri, fue, fue2, str) { // from class: com.oplus.aiunit.vision.jm9
            public final /* synthetic */ Uri b;
            public final /* synthetic */ fue c;
            public final /* synthetic */ fue d;
            public final /* synthetic */ String e;

            {
                this.b = r2;
                this.c = r3;
                this.d = r4;
                this.e = r5;
            }

            @Override // java.lang.Runnable
            public final void run() {
                mm9 mm9 = mm9.this;
                Intrinsics.checkNotNullParameter(mm9, "this$0");
                Uri uri2 = this.b;
                Intrinsics.checkNotNullParameter(uri2, "$result");
                fue fue3 = this.c;
                Intrinsics.checkNotNullParameter(fue3, "$itemPath");
                fue fue4 = this.d;
                Intrinsics.checkNotNullParameter(fue4, "$albumPath");
                String str2 = this.e;
                Intrinsics.checkNotNullParameter(str2, "$filePath");
                mm9.getClass();
                t3c.a().post(new b9(mm9, 1));
                if (!mm9.m) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("uri", uri2);
                    if (fue3 != null) {
                        linkedHashMap.put("itemPath", fue3);
                    }
                    if (fue4 != null) {
                        linkedHashMap.put("albumPath", fue4);
                    }
                    mm9.l("result_success", linkedHashMap, new gxc.c("success", null), false);
                    kim.g(R$string.base_dialog_transform_to_jpeg_done);
                    return;
                }
                t5o t5o = mm9.k;
                if (t5o != null) {
                    t5o.j(new km9.a(mm9, str2, uri2, fue4));
                }
            }
        }, 200);
    }
}
