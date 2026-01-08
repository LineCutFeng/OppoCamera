package com.oplus.aiunit.vision;

import android.content.Context;
import com.heytap.addon.media.MediaFile;
import com.oplus.aiunit.vision.qce;
import com.oplus.aiunit.vision.uam;
import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.opmerge.OpMergeEffect;
import com.oplus.tool.trackinglib.GLog;
import com.oplus.tool.trackinglib.MediaType;
import com.oplus.tool.trackinglib.OpKey;
import com.oplus.tool.trackinglib.OpType;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: FileOperationTrackHelper.kt */
@DebugMetadata(c = "com.oplus.gallery.business_lib.track.FileOperationTrackHelper$track$1", f = "FileOperationTrackHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nFileOperationTrackHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FileOperationTrackHelper.kt\ncom/oplus/gallery/business_lib/track/FileOperationTrackHelper$track$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,196:1\n1855#2,2:197\n*S KotlinDebug\n*F\n+ 1 FileOperationTrackHelper.kt\ncom/oplus/gallery/business_lib/track/FileOperationTrackHelper$track$1\n*L\n156#1:197,2\n*E\n"})
/* loaded from: classes8.dex */
public final class nv7 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ List<String> $filePaths;
    final /* synthetic */ OpType $op;
    final /* synthetic */ String $opPath;
    final /* synthetic */ String $tgtDirPath;
    int label;

    /* compiled from: FileOperationTrackHelper.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<SingleTrack, Unit> {
        final /* synthetic */ Map<String, String> $properties;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Map<String, String> map) {
            super(1);
            this.$properties = map;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SingleTrack singleTrack) {
            invoke(singleTrack);
            return Unit.INSTANCE;
        }

        public final void invoke(SingleTrack singleTrack) {
            Intrinsics.checkNotNullParameter(singleTrack, "it");
            singleTrack.putProperties(this.$properties);
            singleTrack.save();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public nv7(Context context, OpType opType, String str, String str2, List<String> list, Continuation<? super nv7> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$op = opType;
        this.$opPath = str;
        this.$tgtDirPath = str2;
        this.$filePaths = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new nv7(this.$context, this.$op, this.$opPath, this.$tgtDirPath, this.$filePaths, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Lazy lazy;
        boolean z;
        Iterable<pce> iterable;
        MediaType mediaType;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            ov7 ov7 = ov7.f8236a;
            Context context = this.$context;
            OpType opType = this.$op;
            String str = this.$opPath;
            String str2 = this.$tgtDirPath;
            List<String> list = this.$filePaths;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (String str3 : list) {
                String a2 = que.b.a(str3);
                if (a2 == null) {
                    a2 = "";
                }
                arrayList.add(a2);
            }
            synchronized (ov7) {
                Intrinsics.checkNotNullParameter(context, "context");
                lazy = LazyKt.lazy(new oce(context));
            }
            qce.a aVar = new qce.a();
            Intrinsics.checkNotNullParameter(opType, OpMergeEffect.EFFECT_NAME);
            aVar.f8925a = opType;
            Date date = new Date(System.currentTimeMillis());
            uam.k kVar = uam.f10726a;
            String format = new SimpleDateFormat("yyyy/MM/dd HH:mm").format(date);
            Intrinsics.checkNotNullExpressionValue(format, "getAccurateTime(...)");
            Intrinsics.checkNotNullParameter(format, "opTime");
            aVar.b = format;
            Intrinsics.checkNotNullParameter(str, "opPath");
            aVar.c = str;
            Intrinsics.checkNotNullParameter(str2, "tgtDirPath");
            if (!(StringsKt__StringsJVMKt.endsWith$default(str2, "/", false, 2, null))) {
                str2 = Intrinsics.stringPlus(str2, "/");
            }
            aVar.e = str2;
            Intrinsics.checkNotNullParameter(arrayList, "filePathList");
            aVar.g = arrayList;
            qce qce = new qce();
            OpType opType2 = aVar.f8925a;
            Intrinsics.checkNotNullParameter(opType2, "<set-?>");
            qce.f8924a = opType2;
            String str4 = aVar.b;
            Intrinsics.checkNotNullParameter(str4, "<set-?>");
            qce.b = str4;
            String str5 = aVar.c;
            Intrinsics.checkNotNullParameter(str5, "<set-?>");
            qce.c = str5;
            String str6 = aVar.d;
            Intrinsics.checkNotNullParameter(str6, "<set-?>");
            qce.d = str6;
            String str7 = aVar.e;
            Intrinsics.checkNotNullParameter(str7, "<set-?>");
            qce.e = str7;
            MediaType mediaType2 = aVar.f;
            Intrinsics.checkNotNullParameter(mediaType2, "<set-?>");
            qce.f = mediaType2;
            List<String> list2 = aVar.g;
            Intrinsics.checkNotNullParameter(list2, "<set-?>");
            qce.g = list2;
            Intrinsics.checkNotNullParameter(qce, "maker");
            ArrayList arrayList2 = new ArrayList();
            boolean z2 = false;
            if (qce.e.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z && !((nwh) lazy.getValue()).c(qce.e)) {
                String a3 = ((nwh) lazy.getValue()).a(qce.e);
                Intrinsics.checkNotNullParameter(a3, "<set-?>");
                qce.e = a3;
            }
            boolean c = ((nwh) lazy.getValue()).c(qce.d);
            if (qce.f != MediaType.MEDIA_TYPE_NONE) {
                z2 = true;
            }
            GLog.f16206a.d("OpTracker", x8b.a("classifyByDirPath, dirPathValid=", c, ", mediaTypeValid=", z2), null);
            if (c && z2) {
                pce pce = new pce(qce.f8924a, qce.b, qce.c, qce.d, qce.e, 480);
                pce.a(qce.f, qce.g.size());
                Unit unit = Unit.INSTANCE;
                iterable = CollectionsKt.arrayListOf(pce);
            } else if (qce.g.isEmpty()) {
                pce pce2 = new pce(qce.f8924a, qce.b, qce.c, ((nwh) lazy.getValue()).a(qce.d), ((nwh) lazy.getValue()).a(qce.e), 480);
                pce2.a(qce.f, qce.g.size());
                Unit unit2 = Unit.INSTANCE;
                iterable = CollectionsKt.arrayListOf(pce2);
            } else {
                HashMap hashMap = new HashMap();
                for (String str8 : qce.g) {
                    if (!c) {
                        String a4 = ((nwh) lazy.getValue()).a(str8);
                        pce pce3 = (pce) hashMap.computeIfAbsent(a4, new Function(a4) { // from class: com.oplus.aiunit.vision.nce
                            public final /* synthetic */ String b;

                            {
                                this.b = r2;
                            }

                            @Override // java.util.function.Function
                            public final Object apply(Object obj2) {
                                String str9 = this.b;
                                qce qce2 = qce.this;
                                Intrinsics.checkNotNullParameter(qce2, "$this_apply");
                                Intrinsics.checkNotNullParameter(str9, "$validDirPath");
                                Intrinsics.checkNotNullParameter((String) obj2, "it");
                                return new pce(qce2.f8924a, qce2.b, qce2.c, str9, qce2.e, 480);
                            }
                        });
                        if (z2) {
                            mediaType = qce.f;
                        } else {
                            MediaFile.MediaFileType fileType = MediaFile.getFileType(str8);
                            if (fileType == null) {
                                mediaType = MediaType.MEDIA_TYPE_NONE;
                            } else if (MediaFile.isImageFileType(fileType.fileType)) {
                                mediaType = MediaType.MEDIA_TYPE_IMAGE;
                            } else if (MediaFile.isAudioFileType(fileType.fileType)) {
                                mediaType = MediaType.MEDIA_TYPE_AUDIO;
                            } else if (MediaFile.isVideoFileType(fileType.fileType)) {
                                mediaType = MediaType.MEDIA_TYPE_VIDEO;
                            } else {
                                mediaType = MediaType.MEDIA_TYPE_NONE;
                            }
                        }
                        pce3.a(mediaType, 1);
                    }
                }
                iterable = hashMap.values();
                Intrinsics.checkNotNullExpressionValue(iterable, "map.values");
            }
            for (pce pce4 : iterable) {
                pce4.getClass();
                HashMap hashMap2 = new HashMap();
                hashMap2.put(OpKey.OP.getKey(), pce4.f8433a.getType());
                hashMap2.put(OpKey.OP_TIME.getKey(), pce4.b);
                hashMap2.put(OpKey.OP_PATH.getKey(), pce4.c);
                hashMap2.put(OpKey.DIR_PATH.getKey(), pce4.d);
                hashMap2.put(OpKey.TGT_DIR_PATH.getKey(), pce4.e);
                hashMap2.put(OpKey.ALL_NUM.getKey(), String.valueOf(pce4.f));
                hashMap2.put(OpKey.IMAGE_NUM.getKey(), String.valueOf(pce4.g));
                hashMap2.put(OpKey.AUDIO_NUM.getKey(), String.valueOf(pce4.h));
                hashMap2.put(OpKey.VIDEO_NUM.getKey(), String.valueOf(pce4.i));
                arrayList2.add(hashMap2);
            }
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                ynm.c(kom.b, "file_operation", "2006014", null, false, new a((Map) it.next()), 12);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((nv7) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
