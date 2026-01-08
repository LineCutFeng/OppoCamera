package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import androidx.lifecycle.LifecycleOwnerKt;
import com.oplus.gallery.videoeditorpage.resource.room.entity.VideoAudioItem;
import com.oplus.gallery.videoeditorpage.video.business.music.source.local.LocalAudioFragment;
import com.oplus.gallery.videoeditorpage.video.business.music.viewmodel.EditorSongVM;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: LocalAudioFragment.kt */
@DebugMetadata(c = "com.oplus.gallery.videoeditorpage.video.business.music.source.local.LocalAudioFragment$onComplete$1", f = "LocalAudioFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nLocalAudioFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocalAudioFragment.kt\ncom/oplus/gallery/videoeditorpage/video/business/music/source/local/LocalAudioFragment$onComplete$1\n+ 2 Timing.kt\nkotlin/system/TimingKt\n*L\n1#1,838:1\n17#2,6:839\n*S KotlinDebug\n*F\n+ 1 LocalAudioFragment.kt\ncom/oplus/gallery/videoeditorpage/video/business/music/source/local/LocalAudioFragment$onComplete$1\n*L\n750#1:839,6\n*E\n"})
/* loaded from: classes11.dex */
public final class cvb extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $flag;
    final /* synthetic */ String $outPutFilePath;
    int label;
    final /* synthetic */ LocalAudioFragment this$0;

    /* compiled from: LocalAudioFragment.kt */
    @DebugMetadata(c = "com.oplus.gallery.videoeditorpage.video.business.music.source.local.LocalAudioFragment$onComplete$1$2", f = "LocalAudioFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes11.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ LocalAudioFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(LocalAudioFragment localAudioFragment, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = localAudioFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                di5 di5 = this.this$0.o;
                if (di5 != null) {
                    di5.b();
                }
                LocalAudioFragment localAudioFragment = this.this$0;
                localAudioFragment.V1().B(localAudioFragment.r);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cvb(LocalAudioFragment localAudioFragment, String str, int i, Continuation<? super cvb> continuation) {
        super(2, continuation);
        this.this$0 = localAudioFragment;
        this.$outPutFilePath = str;
        this.$flag = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new cvb(this.this$0, this.$outPutFilePath, this.$flag, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        Bitmap bitmap;
        String str2;
        String str3;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            xb1 xb1 = (xb1) this.this$0.m.getValue();
            String str4 = this.$outPutFilePath;
            xb1.getClass();
            Intrinsics.checkNotNullParameter(str4, "dstFilePath");
            StringBuilder sb = new StringBuilder();
            sb.append(xb1.b);
            sb.append(System.currentTimeMillis());
            sb.append('_');
            Pair<String, String> pair = xb1.c.get(str4);
            if (pair != null) {
                str = pair.getFirst();
            } else {
                str = null;
            }
            String a2 = vdo.a(sb, str, ".jpg");
            String str5 = this.$outPutFilePath;
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            long j = 0;
            try {
                try {
                    if (w7n.b(str5)) {
                        mediaMetadataRetriever.setDataSource(zt4.f13129a, Uri.parse(str5));
                    } else {
                        mediaMetadataRetriever.setDataSource(str5);
                    }
                    bitmap = mediaMetadataRetriever.getFrameAtTime(0);
                    try {
                        mediaMetadataRetriever.release();
                    } catch (Exception e) {
                        kg8.o("BitmapUtils", "createVideoThumbnail,release exception", e);
                    }
                } catch (Exception e2) {
                    kg8.o("BitmapUtils", "createVideoThumbnail e: ", e2);
                    try {
                        mediaMetadataRetriever.release();
                    } catch (Exception e3) {
                        kg8.o("BitmapUtils", "createVideoThumbnail,release exception", e3);
                    }
                    bitmap = null;
                }
                String name = new File(a2).getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                if (bitmap != null) {
                    File file = new File(((xb1) this.this$0.m.getValue()).b);
                    if (!file.exists()) {
                        file.mkdirs();
                    }
                    File file2 = new File(file, name);
                    kg8.e("BitmapUtils", "saveBitmapToLocal start", null);
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(file2);
                        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(fileOutputStream, bitmap.getAllocationByteCount());
                        try {
                            if (!bitmap.compress(Bitmap.CompressFormat.JPEG, 100, bufferedOutputStream)) {
                                kg8.o("BitmapUtils", "saveBitmapToLocal: Bitmap compress failed", null);
                            }
                            bufferedOutputStream.close();
                            fileOutputStream.close();
                        } catch (Throwable th) {
                            try {
                                bufferedOutputStream.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    } catch (Exception e4) {
                        kg8.o("BitmapUtils", "saveBitmapToLocal error:" + e4.getMessage(), null);
                    }
                }
                Pair<String, String> pair2 = ((xb1) this.this$0.m.getValue()).c.get(this.$outPutFilePath);
                if (pair2 != null) {
                    str2 = pair2.getFirst();
                } else {
                    str2 = null;
                }
                Pair<String, String> pair3 = ((xb1) this.this$0.m.getValue()).c.get(this.$outPutFilePath);
                if (pair3 != null) {
                    str3 = pair3.getSecond();
                } else {
                    str3 = null;
                }
                ybn ybn = (ybn) this.this$0.V1().h.getValue();
                VideoAudioItem videoAudioItem = new VideoAudioItem();
                String str6 = this.$outPutFilePath;
                LocalAudioFragment localAudioFragment = this.this$0;
                videoAudioItem.setOriginalVideoPath(str3);
                if (str2 != null) {
                    j = Long.parseLong(str2);
                }
                videoAudioItem.setDateTaken(j);
                videoAudioItem.setIconUrl(a2);
                videoAudioItem.setFilePath(str6);
                videoAudioItem.setChName(str2);
                videoAudioItem.setEnName(str2);
                videoAudioItem.setZhName(str2);
                long currentTimeMillis = System.currentTimeMillis();
                localAudioFragment.V1().getClass();
                videoAudioItem.setTimeSecondLength(EditorSongVM.C(str6));
                kg8.b("LocalAudioFragment", 3, "[onComplete] cost: " + (System.currentTimeMillis() - currentTimeMillis));
                ij8.b(gq.a("[onComplete], result= ", ybn.d(videoAudioItem), ", "), this.$flag, "LocalAudioFragment", 3);
                Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.this$0), Dispatchers.getMain(), null, new a(this.this$0, null), 2, null);
                return Unit.INSTANCE;
            } catch (Throwable th3) {
                try {
                    mediaMetadataRetriever.release();
                } catch (Exception e5) {
                    kg8.o("BitmapUtils", "createVideoThumbnail,release exception", e5);
                }
                throw th3;
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((cvb) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
