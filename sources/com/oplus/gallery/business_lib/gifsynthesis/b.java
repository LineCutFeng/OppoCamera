package com.oplus.gallery.business_lib.gifsynthesis;

import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.u4c;
import com.oplus.gallery.business_lib.gifsynthesis.GifSynthesisSpecificationChecker;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: GifSynthesisSpecificationChecker.kt */
/* loaded from: classes8.dex */
public final class b extends Lambda implements Function1<GifSynthesisSpecificationChecker.a, Unit> {
    final /* synthetic */ Ref.IntRef $imageCount;
    final /* synthetic */ Ref.IntRef $invalidFormatImageCount;
    final /* synthetic */ Ref.IntRef $invalidPixelImageCount;
    final /* synthetic */ Function1<GifSynthesisSpecificationChecker.a, Unit> $resultCallback;
    final /* synthetic */ ArrayList<fue> $validImagePaths;

    /* compiled from: GifSynthesisSpecificationChecker.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Ref.IntRef $imageCount;
        final /* synthetic */ Ref.IntRef $invalidFormatImageCount;
        final /* synthetic */ Ref.IntRef $invalidPixelImageCount;
        final /* synthetic */ GifSynthesisSpecificationChecker.a $result;
        final /* synthetic */ ArrayList<fue> $validImagePaths;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Ref.IntRef intRef, ArrayList<fue> arrayList, Ref.IntRef intRef2, Ref.IntRef intRef3, GifSynthesisSpecificationChecker.a aVar) {
            super(0);
            this.$imageCount = intRef;
            this.$validImagePaths = arrayList;
            this.$invalidFormatImageCount = intRef2;
            this.$invalidPixelImageCount = intRef3;
            this.$result = aVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("imageCount=");
            sb.append(this.$imageCount.element);
            sb.append(" validCount=");
            u4c.b(this.$validImagePaths, sb, " invalidFormatImageCount=");
            sb.append(this.$invalidFormatImageCount.element);
            sb.append(" invalidPixelImageCount=");
            sb.append(this.$invalidPixelImageCount.element);
            sb.append(" result=");
            sb.append(this.$result);
            return sb.toString();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.gallery.business_lib.gifsynthesis.GifSynthesisSpecificationChecker$a, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b(Function1<? super GifSynthesisSpecificationChecker.a, Unit> function1, Ref.IntRef intRef, ArrayList<fue> arrayList, Ref.IntRef intRef2, Ref.IntRef intRef3) {
        super(1);
        this.$resultCallback = function1;
        this.$imageCount = intRef;
        this.$validImagePaths = arrayList;
        this.$invalidFormatImageCount = intRef2;
        this.$invalidPixelImageCount = intRef3;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(GifSynthesisSpecificationChecker.a aVar) {
        invoke(aVar);
        return Unit.INSTANCE;
    }

    public final void invoke(GifSynthesisSpecificationChecker.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "result");
        kg8.i("GifSynthesisSpecificationChecker", new a(this.$imageCount, this.$validImagePaths, this.$invalidFormatImageCount, this.$invalidPixelImageCount, aVar), 2);
        this.$resultCallback.invoke(aVar);
    }
}
