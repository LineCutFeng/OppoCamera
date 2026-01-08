package com.oplus.gallery.framework.abilities.hardware.localhdr;

import androidx.annotation.WorkerThread;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.m7a;
import com.oplus.aiunit.vision.tsb;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: LocalHdrDecision.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001J\u0011\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H J\u0011\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H J\t\u0010\n\u001a\u00020\u0004H ¨\u0006\u000b"}, d2 = {"Lcom/oplus/gallery/framework/abilities/hardware/localhdr/LocalHdrDecision;", "", "", "rusData", "", "createRusConfiguration", "", "metaData", "", "matchRusInfo", "destroyRusConfiguration", "hardwareability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class LocalHdrDecision {

    /* renamed from: a  reason: collision with root package name */
    public final m7a f14160a;
    public final String b;
    public final ReentrantReadWriteLock c;
    public volatile boolean d;

    /* compiled from: LocalHdrDecision.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ LocalHdrDecision this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(LocalHdrDecision localHdrDecision) {
            super(0);
            this.this$0 = localHdrDecision;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "createDecisionConfig rusData: " + this.this$0.b;
        }
    }

    /* compiled from: LocalHdrDecision.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ LocalHdrDecision this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(LocalHdrDecision localHdrDecision) {
            super(0);
            this.this$0 = localHdrDecision;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "destroyDecisionConfig: " + this.this$0.d;
        }
    }

    /* compiled from: LocalHdrDecision.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ Ref.IntRef $result;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Ref.IntRef intRef) {
            super(0);
            this.$result = intRef;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "isDisplayLocalHdrCheckByDecision: " + this.$result.element;
        }
    }

    static {
        tsb.b("LocalHdrRus-jni");
    }

    public LocalHdrDecision(m7a m7a) {
        this.f14160a = m7a;
        this.b = m7a != null ? m7a.R6("local_hdr_rus_content", null) : null;
        this.c = new ReentrantReadWriteLock();
    }

    private final native void createRusConfiguration(String str);

    private final native void destroyRusConfiguration();

    private final native int matchRusInfo(byte[] bArr);

    @WorkerThread
    public final void a() {
        int i;
        kg8.i("LocalHdrDecision", new a(this), 2);
        ReentrantReadWriteLock reentrantReadWriteLock = this.c;
        ReentrantReadWriteLock.ReadLock readLock = reentrantReadWriteLock.readLock();
        int i2 = 0;
        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
            i = reentrantReadWriteLock.getReadHoldCount();
        } else {
            i = 0;
        }
        for (int i3 = 0; i3 < i; i3++) {
            readLock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            String str = this.b;
            if (str != null) {
                if (!this.d) {
                    Result.Companion companion = Result.Companion;
                    createRusConfiguration(str);
                    Throwable r5 = Result.m102exceptionOrNullimpl(Result.m99constructorimpl(Unit.INSTANCE));
                    if (r5 != null) {
                        kg8.o("LocalHdrDecision", "createDecisionConfig: " + r5.getMessage(), null);
                    }
                    this.d = true;
                }
                Unit unit = Unit.INSTANCE;
            }
            while (i2 < i) {
                readLock.lock();
                i2++;
            }
            writeLock.unlock();
        } catch (Throwable th) {
            while (i2 < i) {
                readLock.lock();
                i2++;
            }
            writeLock.unlock();
            throw th;
        }
    }

    @WorkerThread
    public final void b() {
        int i;
        kg8.i("LocalHdrDecision", new b(this), 2);
        ReentrantReadWriteLock reentrantReadWriteLock = this.c;
        ReentrantReadWriteLock.ReadLock readLock = reentrantReadWriteLock.readLock();
        int i2 = 0;
        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
            i = reentrantReadWriteLock.getReadHoldCount();
        } else {
            i = 0;
        }
        for (int i3 = 0; i3 < i; i3++) {
            readLock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            if (this.b != null) {
                if (this.d) {
                    Result.Companion companion = Result.Companion;
                    destroyRusConfiguration();
                    Throwable r5 = Result.m102exceptionOrNullimpl(Result.m99constructorimpl(Unit.INSTANCE));
                    if (r5 != null) {
                        kg8.o("LocalHdrDecision", "destroyDecisionConfig: " + r5.getMessage(), null);
                    }
                    this.d = false;
                }
                Unit unit = Unit.INSTANCE;
            }
            while (i2 < i) {
                readLock.lock();
                i2++;
            }
            writeLock.unlock();
        } catch (Throwable th) {
            while (i2 < i) {
                readLock.lock();
                i2++;
            }
            writeLock.unlock();
            throw th;
        }
    }

    @WorkerThread
    public final boolean c(byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "metaData");
        ReentrantReadWriteLock.ReadLock readLock = this.c.readLock();
        readLock.lock();
        try {
            Ref.IntRef intRef = new Ref.IntRef();
            intRef.element = -2;
            if (this.b != null && this.d) {
                Result.Companion companion = Result.Companion;
                intRef.element = matchRusInfo(bArr);
                Throwable r5 = Result.m102exceptionOrNullimpl(Result.m99constructorimpl(Unit.INSTANCE));
                if (r5 != null) {
                    kg8.o("LocalHdrDecision", "isDisplayLocalHdrCheckByDecision: " + r5.getMessage(), null);
                }
            }
            kg8.i("LocalHdrDecision", new c(intRef), 2);
            boolean z = true;
            if (intRef.element == 1) {
                z = false;
            }
            return z;
        } finally {
            readLock.unlock();
        }
    }
}
