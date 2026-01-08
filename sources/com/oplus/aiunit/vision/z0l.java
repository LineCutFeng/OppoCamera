package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.media.MediaPlayer;
import android.net.Uri;
import com.oplus.gallery.standard_lib.codec.player.AVController;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.storyboard.StoryBoardUtils;
import com.videoeditor.requestconverter.utils.UriUtils;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: SongPlayer.kt */
@SourceDebugExtension({"SMAP\nSongPlayer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SongPlayer.kt\ncom/oplus/gallery/videoeditorpage/video/business/music/player/SongPlayer$setDataSource$1\n+ 2 Timing.kt\nkotlin/system/TimingKt\n*L\n1#1,281:1\n17#2,6:282\n*S KotlinDebug\n*F\n+ 1 SongPlayer.kt\ncom/oplus/gallery/videoeditorpage/video/business/music/player/SongPlayer$setDataSource$1\n*L\n90#1:282,6\n*E\n"})
/* loaded from: classes11.dex */
public final class z0l extends Lambda implements Function0<Unit> {
    final /* synthetic */ String $path;
    final /* synthetic */ a1l this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public z0l(String str, a1l a1l) {
        super(0);
        this.$path = str;
        this.this$0 = a1l;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        Object obj;
        String str = this.$path;
        a1l a1l = this.this$0;
        long currentTimeMillis = System.currentTimeMillis();
        try {
            Result.Companion companion = Result.Companion;
            if (StringsKt__StringsJVMKt.startsWith$default(str, StoryBoardUtils.ASSETS_PATH_HEAD, false, 2, null)) {
                AssetFileDescriptor openFd = a1l.f1754a.getAssets().openFd(StringsKt__StringsJVMKt.replace$default(str, StoryBoardUtils.ASSETS_PATH_HEAD, "", false, 4, (Object) null));
                Intrinsics.checkNotNullExpressionValue(openFd, "openFd(...)");
                a1l.e.setDataSource(openFd.getFileDescriptor(), openFd.getStartOffset(), openFd.getLength());
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(openFd, null);
            } else if (StringsKt__StringsJVMKt.startsWith$default(str, UriUtils.CONTENT_PREFIX, false, 2, null)) {
                MediaPlayer mediaPlayer = a1l.e;
                Context context = zt4.f13129a;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                mediaPlayer.setDataSource(context, Uri.parse(str));
            } else {
                a1l.e.setDataSource(str);
            }
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m106isSuccessimpl(obj)) {
            Unit unit2 = (Unit) obj;
            a1l.c = AVController.PlaybackState.INITIALIZED;
        }
        Throwable r0 = Result.m102exceptionOrNullimpl(obj);
        if (r0 != null) {
            a1l.c = AVController.PlaybackState.ERROR;
            v83.f("[setDataSource], error = ", r0, "SongPlayer", 3, null);
        }
        vp1.d("[setDataSource], cost = ", System.currentTimeMillis() - currentTimeMillis, "SongPlayer", 3);
    }
}
