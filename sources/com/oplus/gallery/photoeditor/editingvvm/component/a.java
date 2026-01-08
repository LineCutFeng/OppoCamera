package com.oplus.gallery.photoeditor.editingvvm.component;

import com.oplus.aiunit.vision.c5i;
import com.oplus.aiunit.vision.hm4;
import com.oplus.aiunit.vision.t3c;
import com.oplus.gallery.framework.abilities.download.ProcessResultCode;
import com.oplus.gallery.photoeditor.editingvvm.component.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DownloadObserver.kt */
/* loaded from: classes10.dex */
public final class a implements hm4.a {

    /* renamed from: a  reason: collision with root package name */
    public AbstractC0922a f14789a;
    public b b;
    public c5i c;
    public hm4.a d;
    public int e;

    /* compiled from: DownloadObserver.kt */
    /* renamed from: com.oplus.gallery.photoeditor.editingvvm.component.a$a  reason: collision with other inner class name */
    /* loaded from: classes10.dex */
    public interface AbstractC0922a {
        void a(int i);

        void c();

        void e();
    }

    /* compiled from: DownloadObserver.kt */
    /* loaded from: classes10.dex */
    public interface b {
        void a();

        void b();
    }

    @Override // com.oplus.aiunit.vision.hm4.a
    public final void a() {
        hm4.a aVar = this.d;
        if (aVar != null) {
            aVar.a();
        }
        AbstractC0922a aVar2 = this.f14789a;
        if (aVar2 != null) {
            aVar2.e();
        }
    }

    @Override // com.oplus.aiunit.vision.hm4.a
    public final void b(c5i c5i) {
        Intrinsics.checkNotNullParameter(c5i, "result");
        hm4.a aVar = this.d;
        if (aVar != null) {
            aVar.b(c5i);
        }
        AbstractC0922a aVar2 = this.f14789a;
        if (aVar2 != null) {
            aVar2.c();
        }
    }

    @Override // com.oplus.aiunit.vision.rn.a
    public final void c(c5i c5i) {
        Intrinsics.checkNotNullParameter(c5i, "result");
        hm4.a aVar = this.d;
        if (aVar != null) {
            aVar.c(c5i);
        }
        this.c = c5i;
        b bVar = this.b;
        if (bVar != null) {
            bVar.b();
        }
    }

    public final void d(Function0 function0, Function0 function02, Function0 function03, Function1 function1) {
        Intrinsics.checkNotNullParameter(function0, "isCanceled");
        Intrinsics.checkNotNullParameter(function1, "updateProgress");
        Intrinsics.checkNotNullParameter(function02, "isInstalled");
        t3c.a().postDelayed(new Runnable(this, function1, function02, function03) { // from class: com.oplus.aiunit.vision.kt5
            public final /* synthetic */ a b;
            public final /* synthetic */ Function1 c;
            public final /* synthetic */ Function0 d;
            public final /* synthetic */ Function0 e;

            {
                this.b = r2;
                this.c = r3;
                this.d = r4;
                this.e = r5;
            }

            @Override // java.lang.Runnable
            public final void run() {
                Function0 function04 = Function0.this;
                Intrinsics.checkNotNullParameter(function04, "$isCanceled");
                a aVar = this.b;
                Intrinsics.checkNotNullParameter(aVar, "this$0");
                Function1 function12 = this.c;
                Intrinsics.checkNotNullParameter(function12, "$updateProgress");
                Function0 function05 = this.d;
                Intrinsics.checkNotNullParameter(function05, "$isInstalled");
                if (!((Boolean) function04.invoke()).booleanValue()) {
                    int i = aVar.e;
                    aVar.e = i + 1;
                    function12.invoke(Integer.valueOf((i * 3) + 70));
                    int i2 = aVar.e;
                    Function0 function06 = this.e;
                    if (i2 < 10) {
                        aVar.d(function04, function05, function06, function12);
                    } else if (((Boolean) function05.invoke()).booleanValue() && function06 != null) {
                        function06.invoke();
                    }
                }
            }
        }, 100);
    }

    public final void e(b bVar) {
        this.b = bVar;
        c5i c5i = this.c;
        if (c5i != null) {
            if (c5i.f2652a == ProcessResultCode.SUCCESS) {
                if (bVar != null) {
                    bVar.a();
                }
            } else if (bVar != null) {
                bVar.b();
            }
        }
    }

    @Override // com.oplus.aiunit.vision.rn.a
    public final void onCancel() {
        hm4.a aVar = this.d;
        if (aVar != null) {
            aVar.onCancel();
        }
    }

    @Override // com.oplus.aiunit.vision.rn.a
    public final void onProgress(int i) {
        hm4.a aVar = this.d;
        if (aVar != null) {
            aVar.onProgress(i);
        }
        AbstractC0922a aVar2 = this.f14789a;
        if (aVar2 != null) {
            aVar2.a(i);
        }
    }

    @Override // com.oplus.aiunit.vision.rn.a
    public final void onStart() {
        hm4.a aVar = this.d;
        if (aVar != null) {
            aVar.onStart();
        }
    }

    @Override // com.oplus.aiunit.vision.rn.a
    public final void onSuccess() {
        hm4.a aVar = this.d;
        if (aVar != null) {
            aVar.onSuccess();
        }
        this.c = new c5i(ProcessResultCode.SUCCESS);
        b bVar = this.b;
        if (bVar != null) {
            bVar.a();
        }
    }
}
