package com.oplus.gallery.videoeditorpage.video.business.replace;

import android.graphics.Bitmap;
import com.google.common.collect.Lists;
import com.meicam.sdk.NvsIconGenerator;
import com.oplus.aiunit.vision.ipa;
import com.oplus.aiunit.vision.jp6;
import com.oplus.aiunit.vision.jw6;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kim;
import com.oplus.aiunit.vision.lp6;
import com.oplus.aiunit.vision.n7h;
import com.oplus.aiunit.vision.o7h;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.ubm;
import com.oplus.aiunit.vision.vlc;
import com.oplus.gallery.videoeditorpage.R$string;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.MeicamTimeline;
import com.oplus.gallery.videoeditorpage.memories.util.VideoEditorTrackerHelper;
import com.oplus.gallery.videoeditorpage.video.app.EditorActivity;
import com.oplus.gallery.videoeditorpage.video.controler.EditorControlView;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: EditorReplaceHelper.kt */
@SourceDebugExtension({"SMAP\nEditorReplaceHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditorReplaceHelper.kt\ncom/oplus/gallery/videoeditorpage/video/business/replace/EditorReplaceHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,328:1\n1855#2,2:329\n*S KotlinDebug\n*F\n+ 1 EditorReplaceHelper.kt\ncom/oplus/gallery/videoeditorpage/video/business/replace/EditorReplaceHelper\n*L\n283#1:329,2\n*E\n"})
/* loaded from: classes11.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public static final a f15779a = new a();
    public static final NvsIconGenerator b = new NvsIconGenerator();
    public static Bitmap c;

    /* compiled from: EditorReplaceHelper.kt */
    /* renamed from: com.oplus.gallery.videoeditorpage.video.business.replace.a$a  reason: collision with other inner class name */
    /* loaded from: classes11.dex */
    public interface AbstractC1041a {
    }

    public static final void a(a aVar, EditorActivity editorActivity, EditorControlView editorControlView, ipa ipa, AbstractC1041a aVar2, Pair pair) {
        aVar.getClass();
        o7h o7h = (o7h) pair.getSecond();
        if (o7h == null) {
            kim.c(R$string.videoeditor_notif_not_supported);
            VideoEditorTrackerHelper.a("2", "3");
            return;
        }
        qlc qlc = (qlc) pair.getFirst();
        VideoEditorTrackerHelper.c(qlc, o7h);
        if (vlc.x(qlc) || vlc.r(qlc)) {
            String str = o7h.b;
            Intrinsics.checkNotNullExpressionValue(str, "realUri");
            kg8.b("EditorReplaceHelper", 3, "[getFirstThumbnail] start");
            NvsIconGenerator nvsIconGenerator = b;
            nvsIconGenerator.setIconCallback(new lp6());
            nvsIconGenerator.getIcon(str, 0, 0);
            new ubm();
            Intrinsics.checkNotNullParameter(o7h, "itemInfo");
            n7h n7h = n7h.f7473a;
            ArrayList newArrayList = Lists.newArrayList(o7h);
            Intrinsics.checkNotNullExpressionValue(newArrayList, "newArrayList(...)");
            n7h.getClass();
            MeicamTimeline a2 = n7h.a(newArrayList, null, null);
            if (a2 != null) {
                editorControlView.getEditorStateManager().a(new c(editorActivity, editorControlView, a2, ipa, aVar2, o7h));
                return;
            }
            return;
        }
        ((jw6) aVar2).a(o7h, new jp6(ipa.s(), ipa.E(), o7h.d, o7h.m));
    }
}
