package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.d4a;
import com.oplus.aiunit.vision.f47;
import com.oplus.gallery.photoeditor.editingvvm.eliminate.engine.EliminateState;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: EliminateVM.kt */
/* loaded from: classes10.dex */
public final class w47 extends Lambda implements Function1<mp6, Unit> {
    final /* synthetic */ Ref.ObjectRef<EliminateState> $errorState;
    final /* synthetic */ Ref.BooleanRef $isSuccess;
    final /* synthetic */ String $segmentCacheKey;
    final /* synthetic */ d4a.a $segmentPersonCountObserver;
    final /* synthetic */ d4a.a $segmentResponseResultObserver;
    final /* synthetic */ long $start;
    final /* synthetic */ d4a $this_apply;
    final /* synthetic */ f47.b this$0;

    /* compiled from: EliminateVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ mp6 $state;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(mp6 mp6) {
            super(0);
            this.$state = mp6;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[performSegment] onResult: " + this.$state;
        }
    }

    /* compiled from: EliminateVM.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isSizeSupportSegment;
        final /* synthetic */ Object $segmentInfo;
        final /* synthetic */ Bitmap $segmentMask;
        final /* synthetic */ byte[] $segmentMaskArray;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Object obj, boolean z, Bitmap bitmap, byte[] bArr) {
            super(0);
            this.$segmentInfo = obj;
            this.$isSizeSupportSegment = z;
            this.$segmentMask = bitmap;
            this.$segmentMaskArray = bArr;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[performSegment] segmentInfo=" + this.$segmentInfo + ", isSizeSupportSegment=" + this.$isSizeSupportSegment + ", segmentMask=" + this.$segmentMask + ", segmentMaskArray=" + this.$segmentMaskArray;
        }
    }

    /* compiled from: EliminateVM.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ Ref.ObjectRef<EliminateState> $errorState;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Ref.ObjectRef<EliminateState> objectRef) {
            super(0);
            this.$errorState = objectRef;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[performSegment] failed, segmentErrorState=" + this.$errorState.element;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public w47(long j, f47.b bVar, Ref.BooleanRef booleanRef, Ref.ObjectRef<EliminateState> objectRef, d4a d4a, d4a.a aVar, d4a.a aVar2, String str) {
        super(1);
        this.$start = j;
        this.this$0 = bVar;
        this.$isSuccess = booleanRef;
        this.$errorState = objectRef;
        this.$this_apply = d4a;
        this.$segmentPersonCountObserver = aVar;
        this.$segmentResponseResultObserver = aVar2;
        this.$segmentCacheKey = str;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(mp6 mp6) {
        invoke(mp6);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r12v26, types: [T, com.oplus.gallery.photoeditor.editingvvm.eliminate.engine.EliminateState] */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x012d, code lost:
        if (r4 == null) goto L_0x0137;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke(com.oplus.aiunit.vision.mp6 r12) {
        /*
        // Method dump skipped, instructions count: 409
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.w47.invoke(com.oplus.aiunit.vision.mp6):void");
    }
}
