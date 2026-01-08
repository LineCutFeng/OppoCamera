package com.oplus.aiunit.vision;

import android.os.Message;
import com.oplus.dmp.sdk.BusinessConstants;
import java.io.File;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CoBoxExportWorker.kt */
/* loaded from: classes8.dex */
public final class d04 implements zen {

    /* renamed from: a  reason: collision with root package name */
    public final d f3066a;
    public final a b;
    public final b c;
    public final c d;

    /* compiled from: CoBoxExportWorker.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function2<String, String, File> {
        final /* synthetic */ lz3 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(lz3 lz3) {
            super(2);
            this.this$0 = lz3;
        }

        public final File invoke(String str, String str2) {
            Intrinsics.checkNotNullParameter(str, "prefix");
            Intrinsics.checkNotNullParameter(str2, "extension");
            return this.this$0.e.c().invoke(str, str2);
        }
    }

    public d04(lz3 lz3) {
        this.f3066a = new d(lz3);
        this.b = new a(this, lz3);
        this.c = new b(lz3);
        this.d = new c(lz3);
    }

    @Override // com.oplus.aiunit.vision.zen
    public final Function1<Float, Unit> a() {
        return this.f3066a;
    }

    @Override // com.oplus.aiunit.vision.zen
    public final Function1<File, Unit> b() {
        return this.d;
    }

    @Override // com.oplus.aiunit.vision.zen
    public final Function2<String, String, File> c() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.zen
    public final Function1<zh7, Unit> d() {
        return this.b;
    }

    /* compiled from: CoBoxExportWorker.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function1<File, Unit> {
        final /* synthetic */ lz3 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(lz3 lz3) {
            super(1);
            this.this$0 = lz3;
        }

        public final void invoke(File file) {
            Intrinsics.checkNotNullParameter(file, BusinessConstants.AI_RECALL_RESOURCE_FILE);
            this.this$0.e.b().invoke(file);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(File file) {
            invoke(file);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: CoBoxExportWorker.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<zh7, Unit> {
        final /* synthetic */ d04 this$0;
        final /* synthetic */ lz3 this$1;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(d04 d04, lz3 lz3) {
            super(1);
            this.this$0 = d04;
            this.this$1 = lz3;
        }

        public final void invoke(zh7 zh7) {
            Unit unit;
            if (zh7 != null) {
                this.this$1.i(6, zh7);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                lz3 lz3 = this.this$1;
                lz3.l = true;
                lz3.i(2, null);
            }
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(zh7 zh7) {
            invoke(zh7);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: CoBoxExportWorker.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function1<Float, Unit> {
        final /* synthetic */ lz3 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(lz3 lz3) {
            super(1);
            this.this$0 = lz3;
        }

        public final void invoke(float f) {
            lz3 lz3 = this.this$0;
            lz3.getClass();
            Message obtain = Message.obtain();
            obtain.what = 5;
            obtain.arg1 = (int) (f * ((float) 100));
            lz3.z.sendMessage(obtain);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Float f) {
            invoke(f.floatValue());
            return Unit.INSTANCE;
        }
    }
}
