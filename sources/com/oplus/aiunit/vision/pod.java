package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.time.Duration;

/* compiled from: OLiveContentDrawableRequester.kt */
@SourceDebugExtension({"SMAP\nOLiveContentDrawableRequester.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OLiveContentDrawableRequester.kt\ncom/oplus/gallery/framework/abilities/resourcing/requester/drawable/OLiveContentDrawableRequester$request$1\n+ 2 measureTime.kt\nkotlin/time/MeasureTimeKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,164:1\n18#2,4:165\n50#2,7:169\n1#3:176\n*S KotlinDebug\n*F\n+ 1 OLiveContentDrawableRequester.kt\ncom/oplus/gallery/framework/abilities/resourcing/requester/drawable/OLiveContentDrawableRequester$request$1\n*L\n71#1:165,4\n71#1:169,7\n*E\n"})
/* loaded from: classes9.dex */
public final class pod extends Lambda implements Function0<pxa<Drawable>> {
    final /* synthetic */ tod this$0;

    /* compiled from: OLiveContentDrawableRequester.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ long $cost;
        final /* synthetic */ Ref.ObjectRef<hod> $drawable;
        final /* synthetic */ tod this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(tod tod, long j, Ref.ObjectRef<hod> objectRef) {
            super(0);
            this.this$0 = tod;
            this.$cost = j;
            this.$drawable = objectRef;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[request] id: " + ((swb) this.this$0.f10446a).f10117a.z() + ", cost: " + ((Object) Duration.m1465toStringimpl(this.$cost)) + ", cacheOption: " + this.this$0.b.a() + ", drawable: " + this.$drawable.element;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pod(tod tod) {
        super(0);
        this.this$0 = tod;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v4, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r0v13, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r0v39, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [com.oplus.aiunit.vision.pxa<android.graphics.drawable.Drawable>, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v10, types: [T, com.oplus.aiunit.vision.hod] */
    /* JADX WARNING: Removed duplicated region for block: B:103:0x019f  */
    /* JADX WARNING: Removed duplicated region for block: B:116:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00ae  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x00ba  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x00bd  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x00e0  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x00e4  */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x0112  */
    /* JADX WARNING: Unknown variable types count: 2 */
    @Override // kotlin.jvm.functions.Function0
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.pxa<android.graphics.drawable.Drawable> invoke() {
        /*
        // Method dump skipped, instructions count: 422
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.pod.invoke():com.oplus.aiunit.vision.pxa");
    }
}
