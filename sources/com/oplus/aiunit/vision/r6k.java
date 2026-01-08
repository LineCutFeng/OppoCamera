package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import androidx.lifecycle.LifecycleOwnerKt;
import com.oplus.gallery.foundation.fileaccess.GalleryFileProvider;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: ShareConvertHelper.kt */
/* loaded from: classes8.dex */
public final class r6k extends Lambda implements Function2<Map<fue, Uri>, Map<String, Pair<? extends String, ? extends String>>, Unit> {
    final /* synthetic */ boolean $forDirectShare;
    final /* synthetic */ String $packageName;
    final /* synthetic */ q6k this$0;

    /* compiled from: ShareConvertHelper.kt */
    @DebugMetadata(c = "com.oplus.gallery.business_lib.helper.ShareConvertHelper$convertAndShare$1$1", f = "ShareConvertHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Map<fue, Uri> $convertedMap;
        final /* synthetic */ boolean $forDirectShare;
        final /* synthetic */ String $packageName;
        int label;
        final /* synthetic */ q6k this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(q6k q6k, String str, Map<fue, Uri> map, boolean z, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = q6k;
            this.$packageName = str;
            this.$convertedMap = map;
            this.$forDirectShare = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, this.$packageName, this.$convertedMap, this.$forDirectShare, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LinkedHashMap linkedHashMap;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                q6k q6k = this.this$0;
                Function3<Integer, Map<fue, ? extends Uri>, Boolean, Unit> function3 = q6k.d;
                Integer boxInt = Boxing.boxInt(q6k.h);
                q6k q6k2 = this.this$0;
                String str = this.$packageName;
                Map<fue, Uri> map = this.$convertedMap;
                q6k2.getClass();
                boolean contains = CollectionsKt.contains(y8k.f12454a, str);
                Lazy lazy = q6k2.i;
                if (contains) {
                    if (map.isEmpty()) {
                        kg8.b("ShareConvertHelper", 3, "convertToFileProviderUriMap convertedMap is null");
                        function3.invoke(boxInt, map, Boxing.boxBoolean(this.$forDirectShare));
                        return Unit.INSTANCE;
                    }
                    linkedHashMap = new LinkedHashMap();
                    for (Map.Entry<fue, Uri> entry : map.entrySet()) {
                        fue key = entry.getKey();
                        Uri value = entry.getValue();
                        GalleryFileProvider.Companion.getClass();
                        if (GalleryFileProvider.a.h(value)) {
                            String a2 = GalleryFileProvider.a.a(value);
                            if (pv7.w(a2)) {
                                Context context = null;
                                if (str != null) {
                                    Context context2 = zt4.f13129a;
                                    if (context2 != null) {
                                        context = context2;
                                    } else {
                                        Intrinsics.throwUninitializedPropertyAccessException("context");
                                    }
                                    linkedHashMap.put(key, GalleryFileProvider.a.e(context, new tt7(a2), str));
                                } else {
                                    kg8.s("ShareConvertHelper", 3, null, s6k.INSTANCE, 4);
                                }
                            }
                        } else {
                            linkedHashMap.put(key, value);
                            if (str != null) {
                                ((h99) lazy.getValue()).a(value, str);
                            }
                        }
                    }
                    map = linkedHashMap;
                    function3.invoke(boxInt, map, Boxing.boxBoolean(this.$forDirectShare));
                    return Unit.INSTANCE;
                } else if (map.isEmpty()) {
                    kg8.c("ShareConvertHelper", 3, t6k.INSTANCE);
                    function3.invoke(boxInt, map, Boxing.boxBoolean(this.$forDirectShare));
                    return Unit.INSTANCE;
                } else {
                    linkedHashMap = new LinkedHashMap();
                    for (Map.Entry<fue, Uri> entry2 : map.entrySet()) {
                        fue key2 = entry2.getKey();
                        Uri value2 = entry2.getValue();
                        GalleryFileProvider.Companion.getClass();
                        if (GalleryFileProvider.a.g(value2)) {
                            linkedHashMap.put(key2, value2);
                            if (str != null) {
                                ((h99) lazy.getValue()).a(value2, str);
                            }
                        } else {
                            linkedHashMap.put(key2, value2);
                        }
                    }
                    map = linkedHashMap;
                    function3.invoke(boxInt, map, Boxing.boxBoolean(this.$forDirectShare));
                    return Unit.INSTANCE;
                }
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public r6k(q6k q6k, String str, boolean z) {
        super(2);
        this.this$0 = q6k;
        this.$packageName = str;
        this.$forDirectShare = z;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Map<fue, Uri> map, Map<String, Pair<? extends String, ? extends String>> map2) {
        invoke(map, (Map<String, Pair<String, String>>) map2);
        return Unit.INSTANCE;
    }

    public final void invoke(Map<fue, Uri> map, Map<String, Pair<String, String>> map2) {
        String first;
        String str;
        Intrinsics.checkNotNullParameter(map, "convertedMap");
        Intrinsics.checkNotNullParameter(map2, "transStatusMap");
        kg8.b("ShareConvertHelper", 3, "onTransCodingTaskFinished " + map);
        String str2 = "2";
        if (map2.containsKey("heif_image_key")) {
            q6k q6k = this.this$0;
            Pair<String, String> pair = map2.get("heif_image_key");
            if (pair == null || (str = pair.getFirst()) == null) {
                str = str2;
            }
            q6k.e = str;
        }
        if (map2.containsKey("hdr_video_key")) {
            dt9 dt9 = this.this$0.f;
            Pair<String, String> pair2 = map2.get("hdr_video_key");
            if (!(pair2 == null || (first = pair2.getFirst()) == null)) {
                str2 = first;
            }
            dt9.getClass();
            Intrinsics.checkNotNullParameter(str2, "<set-?>");
            dt9.f3407a = str2;
        }
        Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.this$0.f8833a), tfj.i(Dispatchers.INSTANCE), null, new a(this.this$0, this.$packageName, map, this.$forDirectShare, null), 2, null);
    }
}
