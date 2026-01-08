package com.oplus.aiunit.vision;

import android.app.Application;
import androidx.annotation.WorkerThread;
import androidx.collection.ArrayMap;
import com.oplus.aiunit.vision.b4a;
import com.oplus.aiunit.vision.d4a;
import com.oplus.channel.client.utils.Constants;
import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AIBestTakeSessionProxy.kt */
@SourceDebugExtension({"SMAP\nAIBestTakeSessionProxy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIBestTakeSessionProxy.kt\ncom/oplus/gallery/photoeditor/editingvvm/aibesttake/AIBestTakeSessionProxy\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 StandardExt.kt\ncom/oplus/gallery/foundation/util/ext/StandardExtKt\n*L\n1#1,166:1\n29#2:167\n29#2:172\n81#3:168\n81#3:173\n46#4,3:169\n*S KotlinDebug\n*F\n+ 1 AIBestTakeSessionProxy.kt\ncom/oplus/gallery/photoeditor/editingvvm/aibesttake/AIBestTakeSessionProxy\n*L\n58#1:167\n132#1:172\n58#1:168\n132#1:173\n86#1:169,3\n*E\n"})
/* loaded from: classes10.dex */
public final class i6 {

    /* renamed from: a  reason: collision with root package name */
    public final Application f5361a;
    public c9a b;
    public a4a c;
    public d4a d;
    public Function1<Object, Unit> e;

    /* compiled from: AIBestTakeSessionProxy.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ d4a $usage;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(d4a d4a) {
            super(0);
            this.$usage = d4a;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[cancelEffect] cancel effect:" + this.$usage.c().b();
        }
    }

    public i6(Application application) {
        Intrinsics.checkNotNullParameter(application, "app");
        this.f5361a = application;
    }

    @WorkerThread
    public final void a(AvEffect.d dVar, ArrayMap arrayMap, String str, Function1 function1) {
        bh1 bh1;
        Intrinsics.checkNotNullParameter(dVar, "avEffect");
        Intrinsics.checkNotNullParameter(arrayMap, "params");
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(function1, Constants.METHOD_CALLBACK);
        c9a c9a = this.b;
        if (c9a != null) {
            bh1 = c9a.a();
        } else {
            bh1 = null;
        }
        if (bh1 == null) {
            kg8.K("AIBestTakeSessionProxy", "getOrLog: addObservableEffect is null.", null);
            bh1 = null;
        }
        if (bh1 != null) {
            if (this.d != null) {
                kg8.H("AIBestTakeSessionProxy", 3, f6.INSTANCE);
                function1.invoke(null);
                return;
            }
            a4a a4a = this.c;
            if (a4a != null) {
                d4a c = b4a.a.c(bh1, a4a, dVar, false, new g6(arrayMap), 12);
                this.d = c;
                this.e = function1;
                ((fh1) c).e(str, new d4a.a(a4a, c, this, function1) { // from class: com.oplus.aiunit.vision.e6
                    public final /* synthetic */ a4a b;
                    public final /* synthetic */ d4a c;
                    public final /* synthetic */ i6 d;
                    public final /* synthetic */ Function1 e;

                    {
                        this.b = r2;
                        this.c = r3;
                        this.d = r4;
                        this.e = r5;
                    }

                    @Override // com.oplus.aiunit.vision.d4a.a
                    public final void a(Object obj, String str2) {
                        b4a b4a = b4a.this;
                        a4a a4a2 = this.b;
                        d4a d4a = this.c;
                        Intrinsics.checkNotNullParameter(b4a, "$editor");
                        Intrinsics.checkNotNullParameter(a4a2, "$clip");
                        Intrinsics.checkNotNullParameter(d4a, "$effect");
                        i6 i6Var = this.d;
                        Intrinsics.checkNotNullParameter(i6Var, "this$0");
                        Function1 function12 = this.e;
                        Intrinsics.checkNotNullParameter(function12, "$callback");
                        Intrinsics.checkNotNullParameter(str2, "<anonymous parameter 0>");
                        b4a.a.e(b4a, a4a2, d4a, true, false, 24);
                        i6Var.d = null;
                        i6Var.e = null;
                        function12.invoke(obj);
                    }
                });
                return;
            }
            kg8.H("AIBestTakeSessionProxy", 3, h6.INSTANCE);
            function1.invoke(null);
        }
    }

    public final void b() {
        a4a a4a;
        bh1 a2;
        d4a d4a = this.d;
        if (!(d4a == null || (a4a = this.c) == null)) {
            kg8.c("AIBestTakeSessionProxy", 3, new a(d4a));
            c9a c9a = this.b;
            if (!(c9a == null || (a2 = c9a.a()) == null)) {
                a2.X(a4a, d4a);
            }
        }
        Function1<Object, Unit> function1 = this.e;
        if (function1 != null) {
            function1.invoke(null);
        }
    }
}
