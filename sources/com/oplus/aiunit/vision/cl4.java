package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import com.oplus.gallery.framework.app.GalleryApplication;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: ColorSpaceHelper.kt */
@SourceDebugExtension({"SMAP\nColorSpaceHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ColorSpaceHelper.kt\ncom/oplus/gallery/business_lib/helper/ColorSpaceHelper\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,119:1\n29#2:120\n29#2:123\n29#2:125\n81#3:121\n81#3:124\n81#3:126\n1#4:122\n*S KotlinDebug\n*F\n+ 1 ColorSpaceHelper.kt\ncom/oplus/gallery/business_lib/helper/ColorSpaceHelper\n*L\n52#1:120\n68#1:123\n100#1:125\n52#1:121\n68#1:124\n100#1:126\n*E\n"})
/* loaded from: classes8.dex */
public final class cl4 {

    /* renamed from: a  reason: collision with root package name */
    public static final ColorSpace f2835a;
    public static final ColorSpace b;
    public static final ConcurrentHashMap<String, Boolean> c = new ConcurrentHashMap<>();

    /* compiled from: ColorSpaceHelper.kt */
    @DebugMetadata(c = "com.oplus.gallery.business_lib.helper.ColorSpaceHelper$updateColorSpaceIfNeed$1", f = "ColorSpaceHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nColorSpaceHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ColorSpaceHelper.kt\ncom/oplus/gallery/business_lib/helper/ColorSpaceHelper$updateColorSpaceIfNeed$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,119:1\n1855#2:120\n1856#2:122\n1#3:121\n*S KotlinDebug\n*F\n+ 1 ColorSpaceHelper.kt\ncom/oplus/gallery/business_lib/helper/ColorSpaceHelper$updateColorSpaceIfNeed$1\n*L\n84#1:120\n84#1:122\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $key;
        final /* synthetic */ Function1<Boolean, Unit> $onColorSpaceChanged;
        final /* synthetic */ List<Object> $viewDataList;
        int label;

        /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, List<Object> list, Function1<? super Boolean, Unit> function1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$key = str;
            this.$viewDataList = list;
            this.$onColorSpaceChanged = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$key, this.$viewDataList, this.$onColorSpaceChanged, continuation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX DEBUG: Type inference failed for r12v8. Raw type applied. Possible types: java.util.Iterator<T>, java.util.Iterator */
        /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Throwable] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            GalleryApplication galleryApplication;
            AutoCloseable autoCloseable;
            boolean N1;
            Bitmap adjustBitmap;
            GalleryApplication galleryApplication2;
            AutoCloseable autoCloseable2;
            GalleryApplication galleryApplication3;
            AutoCloseable autoCloseable3;
            boolean z;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                ColorSpace colorSpace = cl4.f2835a;
                String str = this.$key;
                Context context = zt4.f13129a;
                th = 0;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = th;
                }
                Context applicationContext = context.getApplicationContext();
                if (applicationContext instanceof GalleryApplication) {
                    galleryApplication = (GalleryApplication) applicationContext;
                } else {
                    galleryApplication = th;
                }
                if (galleryApplication != null) {
                    autoCloseable = galleryApplication.a(c7a.class);
                } else {
                    autoCloseable = th;
                }
                c7a c7a = (c7a) autoCloseable;
                boolean z2 = false;
                if (c7a != null) {
                    try {
                        N1 = c7a.N1();
                    } finally {
                        try {
                            throw th;
                        } finally {
                        }
                    }
                } else {
                    N1 = false;
                }
                if (!N1) {
                    Context context2 = zt4.f13129a;
                    if (context2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                        context2 = th;
                    }
                    Context applicationContext2 = context2.getApplicationContext();
                    if (applicationContext2 instanceof GalleryApplication) {
                        galleryApplication3 = (GalleryApplication) applicationContext2;
                    } else {
                        galleryApplication3 = th;
                    }
                    if (galleryApplication3 != null) {
                        autoCloseable3 = galleryApplication3.a(c7a.class);
                    } else {
                        autoCloseable3 = th;
                    }
                    c7a = (c7a) autoCloseable3;
                    if (c7a != null) {
                        try {
                            Boolean n5 = c7a.n5();
                            if (n5 != null) {
                                z = n5.booleanValue();
                            } else {
                                z = false;
                            }
                        } finally {
                            try {
                                throw th;
                            } finally {
                            }
                        }
                    } else {
                        z = false;
                    }
                    ConcurrentHashMap<String, Boolean> concurrentHashMap = cl4.c;
                    Boolean bool = concurrentHashMap.get(str);
                    if (bool != null && !Intrinsics.areEqual(bool, Boolean.valueOf(z))) {
                        z2 = true;
                    }
                    if (z2) {
                        kg8.c("ColorSpaceHelper", 3, new bl4(str, bool, z));
                    }
                    concurrentHashMap.put(str, Boolean.valueOf(z));
                }
                if (z2) {
                    List<Object> list = this.$viewDataList;
                    if (list != null) {
                        for (Object obj2 : list) {
                            if ((obj2 instanceof f2a) && (adjustBitmap = ((f2a) obj2).getAdjustBitmap()) != null) {
                                ColorSpace colorSpace2 = cl4.f2835a;
                                Intrinsics.checkNotNullParameter(adjustBitmap, "bitmap");
                                ColorSpace colorSpace3 = adjustBitmap.getColorSpace();
                                if (colorSpace3 != null) {
                                    Context context3 = zt4.f13129a;
                                    if (context3 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("context");
                                        context3 = th;
                                    }
                                    Context applicationContext3 = context3.getApplicationContext();
                                    if (applicationContext3 instanceof GalleryApplication) {
                                        galleryApplication2 = (GalleryApplication) applicationContext3;
                                    } else {
                                        galleryApplication2 = th;
                                    }
                                    if (galleryApplication2 != null) {
                                        autoCloseable2 = galleryApplication2.a(c7a.class);
                                    } else {
                                        autoCloseable2 = th;
                                    }
                                    c7a = (c7a) autoCloseable2;
                                    if (c7a != null) {
                                        try {
                                            ColorSpace colorSpace4 = cl4.f2835a;
                                            boolean areEqual = Intrinsics.areEqual(colorSpace3, colorSpace4);
                                            ColorSpace colorSpace5 = cl4.b;
                                            if (areEqual && Intrinsics.areEqual(c7a.n5(), Boolean.TRUE)) {
                                                Boolean e0 = c7a.e0(colorSpace5, adjustBitmap);
                                                if (e0 != null) {
                                                    e0.booleanValue();
                                                }
                                            } else if (!Intrinsics.areEqual(colorSpace3, colorSpace5) || !Intrinsics.areEqual(c7a.n5(), Boolean.FALSE)) {
                                                Unit unit = Unit.INSTANCE;
                                            } else {
                                                Boolean e02 = c7a.e0(colorSpace4, adjustBitmap);
                                                if (e02 != null) {
                                                    e02.booleanValue();
                                                }
                                            }
                                        } finally {
                                            try {
                                                throw th;
                                            } finally {
                                            }
                                        }
                                    }
                                }
                                Boxing.boxBoolean(true);
                            }
                        }
                    }
                    this.$onColorSpaceChanged.invoke(Boxing.boxBoolean(true));
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    static {
        ColorSpace colorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
        Intrinsics.checkNotNullExpressionValue(colorSpace, "get(...)");
        f2835a = colorSpace;
        ColorSpace colorSpace2 = ColorSpace.get(ColorSpace.Named.DISPLAY_P3);
        Intrinsics.checkNotNullExpressionValue(colorSpace2, "get(...)");
        b = colorSpace2;
    }

    public static void a(String str, List list, CoroutineScope coroutineScope, Function1 function1) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(coroutineScope, "viewModelScope");
        Intrinsics.checkNotNullParameter(function1, "onColorSpaceChanged");
        Job unused = BuildersKt__Builders_commonKt.launch$default(coroutineScope, Dispatchers.getIO(), null, new a(str, list, function1, null), 2, null);
    }
}
