package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import com.android.providers.downloads.Downloads;
import com.oplus.aiunit.vision.a7l;
import com.oplus.gallery.basebiz.constants.IntentConstant$CShotPageConstant$Feature;
import com.oplus.gallery.framework.abilities.selection.ISelectionAbility;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.addphoto.GifPhotoAddEditorUIController;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.addphoto.adapter.PhotoMenuThumbAdapter;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.common.GifSynthesisDataManager;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: GifPhotoAddEditorUIController.kt */
@SourceDebugExtension({"SMAP\nGifPhotoAddEditorUIController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GifPhotoAddEditorUIController.kt\ncom/oplus/gallery/pictureeditorpage/app/gifsynthesis/addphoto/GifPhotoAddEditorUIController$actionAddCShotData$2\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,654:1\n29#2:655\n81#3:656\n1549#4:657\n1620#4,3:658\n*S KotlinDebug\n*F\n+ 1 GifPhotoAddEditorUIController.kt\ncom/oplus/gallery/pictureeditorpage/app/gifsynthesis/addphoto/GifPhotoAddEditorUIController$actionAddCShotData$2\n*L\n429#1:655\n429#1:656\n431#1:657\n431#1:658,3\n*E\n"})
/* loaded from: classes10.dex */
public final class e29 extends Lambda implements Function0<Unit> {
    final /* synthetic */ GifSynthesisDataManager $gifSynthesisManager;
    final /* synthetic */ GifPhotoAddEditorUIController this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e29(GifSynthesisDataManager gifSynthesisDataManager, GifPhotoAddEditorUIController gifPhotoAddEditorUIController) {
        super(0);
        this.$gifSynthesisManager = gifSynthesisDataManager;
        this.this$0 = gifPhotoAddEditorUIController;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX DEBUG: Type inference failed for r14v7. Raw type applied. Possible types: java.util.Iterator<T>, java.util.Iterator */
    /* JADX WARN: Type inference failed for: r0v13, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r14v4, types: [com.oplus.gallery.pictureeditorpage.app.gifsynthesis.addphoto.adapter.PhotoMenuThumbAdapter] */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r0v23 */
    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        Bundle bundle = new Bundle();
        GifSynthesisDataManager gifSynthesisDataManager = this.$gifSynthesisManager;
        GifPhotoAddEditorUIController gifPhotoAddEditorUIController = this.this$0;
        bundle.putString("media-set-path", t1l.z0.d(gifSynthesisDataManager.d).toString());
        bundle.putInt("best-picture-media-id", gifSynthesisDataManager.c);
        bundle.putString("cshot-origin_set_path", gifSynthesisDataManager.f.b);
        bundle.putString("media_model_type", "/Local/CshotDetailAlbum");
        bundle.putInt("index-hint", 0);
        bundle.putInt("init_screen_orientation", gifPhotoAddEditorUIController.c.getResources().getConfiguration().orientation);
        bundle.putInt("cshot_jump_to_type", IntentConstant$CShotPageConstant$Feature.CSHOT_GIF_SYNTHESIS_EDITOR.ordinal());
        GifPhotoAddEditorUIController gifPhotoAddEditorUIController2 = this.this$0;
        Context context = gifPhotoAddEditorUIController2.c;
        q8h q8h = gifPhotoAddEditorUIController2.d;
        Intrinsics.checkNotNullExpressionValue(context, "access$getMContext$p$s334244208(...)");
        Context applicationContext = context.getApplicationContext();
        GalleryApplication galleryApplication = applicationContext instanceof GalleryApplication ? (GalleryApplication) applicationContext : null;
        ISelectionAbility iSelectionAbility = (ISelectionAbility) (galleryApplication != 0 ? galleryApplication.a(ISelectionAbility.class) : null);
        if (iSelectionAbility != null) {
            try {
                psj w0 = iSelectionAbility.w0(ISelectionAbility.DataSourceType.TYPE_LOCAL_ALBUM);
                PhotoMenuThumbAdapter photoMenuThumbAdapter = gifPhotoAddEditorUIController2.F;
                PhotoMenuThumbAdapter photoMenuThumbAdapter2 = photoMenuThumbAdapter;
                if (photoMenuThumbAdapter == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("photoMenuThumbAdapter");
                    photoMenuThumbAdapter2 = null;
                }
                List<dxf> list = photoMenuThumbAdapter2.b;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                for (dxf dxf : list) {
                    arrayList.add(fue.b(dxf.f3468a));
                }
                w0.i(CollectionsKt.toSet(arrayList));
                bundle.putInt("cshot_selection_session_id", w0.b);
                new a7l.a((Object) q8h.r0(), bundle, new pkh("router://photopage/cshot_activity"), (Integer) 8, (Bundle) null, false, false, (Function1) null, (int) Downloads.Impl.STATUS_HTTP_EXCEPTION).a();
                q8h.r0().overridePendingTransition(0, 0);
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                try {
                    throw th;
                } finally {
                    AutoCloseableKt.closeFinally(iSelectionAbility, th);
                }
            }
        }
    }
}
