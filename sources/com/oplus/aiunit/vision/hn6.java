package com.oplus.aiunit.vision;

import android.content.Context;
import android.media.MediaMetadataRetriever;
import android.os.ParcelFileDescriptor;
import com.google.gson.reflect.TypeToken;
import com.oplus.aiunit.vision.yce;
import com.oplus.gallery.photoeditor.editingvvm.olive.d;
import com.oplus.gallery.photoeditor.editingvvm.olive.e;
import com.oplus.gallery.pictureeditorpage.app.olive.EditorOliveUIController;
import com.oplus.tblplayer.mediainfo.Mp4Util;
import java.io.FileInputStream;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.LongRange;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: EditorOliveUIController.kt */
@DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.olive.EditorOliveUIController$initData$1", f = "EditorOliveUIController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class hn6 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ npd $livePhoto;
    int label;
    final /* synthetic */ EditorOliveUIController this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hn6(EditorOliveUIController editorOliveUIController, npd npd, Continuation<? super hn6> continuation) {
        super(2, continuation);
        this.this$0 = editorOliveUIController;
        this.$livePhoto = npd;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new hn6(this.this$0, this.$livePhoto, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        long j;
        long j2;
        Object obj2;
        Object obj3;
        Unit unit;
        long j3;
        long j4;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            e D0 = this.this$0.D0();
            npd npd = this.$livePhoto;
            D0.getClass();
            Intrinsics.checkNotNullParameter(npd, "livePhoto");
            D0.g = npd;
            i0d i0d = npd.h;
            if (i0d != null) {
                j = i0d.b;
            } else {
                j = -1;
            }
            if (i0d != null) {
                j2 = i0d.c;
            } else {
                j2 = -1;
            }
            if (j == -1 || j2 == -1) {
                StringBuilder a2 = gq.a("[setDataSource] fail microOffset=", j, ", length=");
                a2.append(j2);
                kg8.K("OLiveViewController", a2.toString(), null);
            } else {
                d dVar = D0.f;
                if (dVar.a()) {
                    kg8.A("OLiveViewController", "[setDataSource] player already prepared");
                } else {
                    try {
                        Result.Companion companion = Result.Companion;
                        D0.f.b(D0.c, j, j2, D0.d);
                        dVar.b.s(-1);
                        obj2 = Result.m99constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.Companion;
                        obj2 = Result.m99constructorimpl(ResultKt.createFailure(th));
                    }
                    Throwable r0 = Result.m102exceptionOrNullimpl(obj2);
                    if (r0 != null) {
                        StringBuilder sb = new StringBuilder("[setDataSource] failed: ");
                        r0.printStackTrace();
                        sb.append(Unit.INSTANCE);
                        kg8.o("OLiveViewController", sb.toString(), null);
                    }
                    if (npd.h == null) {
                        kg8.o("OLiveViewController", "olive not contain video", null);
                    } else {
                        try {
                            yce.a aVar = new yce.a();
                            aVar.c = Boolean.TRUE;
                            aVar.d = D0.c;
                            aVar.a(D0.d);
                            yce yce = new yce(aVar);
                            Intrinsics.checkNotNullExpressionValue(yce, "builder(...)");
                            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                            ut7 j5 = ut7.j();
                            Context context = zt4.f13129a;
                            if (context == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("context");
                                context = null;
                            }
                            ParcelFileDescriptor b = j5.b(context, yce);
                            if (b != null) {
                                i0d i0d2 = npd.h;
                                if (i0d2 != null) {
                                    mediaMetadataRetriever.setDataSource(b.getFileDescriptor(), i0d2.b, i0d2.c);
                                    String extractMetadata = mediaMetadataRetriever.extractMetadata(9);
                                    if (extractMetadata != null) {
                                        Intrinsics.checkNotNull(extractMetadata);
                                        j3 = Long.parseLong(extractMetadata);
                                    } else {
                                        j3 = 0;
                                    }
                                    String extractMetadata2 = mediaMetadataRetriever.extractMetadata(32);
                                    if (extractMetadata2 != null) {
                                        Intrinsics.checkNotNull(extractMetadata2);
                                        j4 = Long.parseLong(extractMetadata2);
                                    } else {
                                        j4 = 0;
                                    }
                                    if (!(j3 == 0 || j4 == 0)) {
                                        FileInputStream fileInputStream = new FileInputStream(D0.d);
                                        String livePhotoExtension = Mp4Util.getLivePhotoExtension(i0d2.a(fileInputStream));
                                        if (livePhotoExtension == null) {
                                            livePhotoExtension = "";
                                        } else {
                                            Intrinsics.checkNotNull(livePhotoExtension);
                                        }
                                        CloseableKt.closeFinally(fileInputStream, null);
                                        Type type = new TypeToken<e.a>() { // from class: com.oplus.gallery.photoeditor.editingvvm.olive.OLiveViewController$initSourceMetaData$1$1$1$1$interpolationType$1
                                        }.getType();
                                        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                                        e.a aVar2 = (e.a) ydb.d(livePhotoExtension, type);
                                        if (aVar2 != null) {
                                            Intrinsics.checkNotNull(aVar2);
                                            D0.k = (int) (((float) j3) / ((float) j4));
                                            D0.j = new ArrayList();
                                            List<Long> a3 = aVar2.a();
                                            if (a3 != null) {
                                                for (Number number : a3) {
                                                    long longValue = number.longValue() / ((long) 1000);
                                                    ArrayList arrayList = D0.j;
                                                    if (arrayList != null) {
                                                        long j6 = (long) D0.k;
                                                        arrayList.add(new LongRange(longValue - j6, longValue + j6));
                                                    }
                                                }
                                            }
                                            ArrayList arrayList2 = D0.j;
                                            if (arrayList2 != null) {
                                                CollectionsKt.reverse(arrayList2);
                                            }
                                            kg8.e("OLiveViewController", "initSourceMetaData: invalidSeekRangeList=" + D0.j + ", frameDuration=" + D0.k, null);
                                            unit = Unit.INSTANCE;
                                            CloseableKt.closeFinally(b, null);
                                        }
                                    }
                                    kg8.o("OLiveViewController", "extractMetadata error " + j3 + ' ' + j4 + ", no need do more", null);
                                    CloseableKt.closeFinally(b, null);
                                    AutoCloseableKt.closeFinally(mediaMetadataRetriever, null);
                                }
                                unit = null;
                                CloseableKt.closeFinally(b, null);
                            } else {
                                unit = null;
                            }
                            AutoCloseableKt.closeFinally(mediaMetadataRetriever, null);
                            obj3 = Result.m99constructorimpl(unit);
                        } catch (Throwable th2) {
                            Result.Companion companion3 = Result.Companion;
                            obj3 = Result.m99constructorimpl(ResultKt.createFailure(th2));
                        }
                        Throwable r13 = Result.m102exceptionOrNullimpl(obj3);
                        if (r13 != null) {
                            n4c.b(r13, new StringBuilder("[initSourceMetaData] failed: "), "OLiveViewController", null);
                        }
                    }
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((hn6) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
