package com.oplus.gallery.videoeditorpage;

import com.oplus.aiunit.vision.k1b;
import com.oplus.aiunit.vision.t6j;
import com.oplus.aiunit.vision.u6j;
import com.oplus.aiunit.vision.v6j;
import com.oplus.aiunit.vision.xn4;
import com.oplus.gallery.basebiz.dfm.IVideoEditorRouterRegister;
import kotlin.Metadata;

/* compiled from: VideoEditorRouterRegister.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/VideoEditorRouterRegister;", "Lcom/oplus/gallery/basebiz/dfm/IVideoEditorRouterRegister;", "<init>", "()V", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class VideoEditorRouterRegister implements IVideoEditorRouterRegister {
    @Override // com.oplus.aiunit.vision.nka
    public final void a() {
        t6j t6j = u6j.f10683a;
        t6j.a(new v6j("router://videoeditor/memories_activity", "com.oplus.gallery.videoeditorpage.memories.app.MemoriesActivity"));
        t6j.a(new v6j("router://videoeditor/video_editor_activity", "com.oplus.gallery.videoeditorpage.video.app.EditorActivity"));
        t6j.a(new v6j("router://videoeditor/video_editor_send_activity", "com.oplus.gallery.videoeditorpage.video.VideoEditorSendActivity"));
        t6j.a(new v6j("router://picture/highlight_clips_fragment", "com.oplus.gallery.videoeditorpage.highlight.HighLightClipsFragment"));
        t6j.a(new v6j("router://picture/highlight_vlog_play_fragment", "com.oplus.gallery.videoeditorpage.highlight.HighLightVLogPlayerFragment"));
        t6j.a(new v6j("router://videoeditor/memories_inner_gallery_activity", "com.oplus.gallery.videoeditorpage.memories.MemoriesViewGalleryInnerActivity"));
        t6j.a(new v6j("router://videoeditor/video_editor_intro_activity", "com.oplus.gallery.videoeditorpage.video.app.EditorIntroActivity"));
    }

    @Override // com.oplus.aiunit.vision.nka
    public final void b() {
        u6j.b.a(new xn4("com.oplus.gallery.business_lib.api.IVideoEditorDM", "com.oplus.gallery.videoeditorpage.VideoEditorDM"));
    }

    @Override // com.oplus.aiunit.vision.nka
    public final void c() {
        u6j.c.a(new k1b("com.oplus.gallery.videoeditorpage.VideoEditorModule", new String[]{"com.coloros.gallery3d", "com.oneplus.gallery"}, 100));
    }
}
