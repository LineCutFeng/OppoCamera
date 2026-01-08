package com.oplus.gallery.sharedalbumpage;

import com.oplus.aiunit.vision.k1b;
import com.oplus.aiunit.vision.t6j;
import com.oplus.aiunit.vision.u6j;
import com.oplus.aiunit.vision.v6j;
import com.oplus.aiunit.vision.xn4;
import com.oplus.gallery.basebiz.dfm.ISharedAlbumRouterRegister;
import kotlin.Metadata;

/* compiled from: SharedAlbumRouterRegister.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/sharedalbumpage/SharedAlbumRouterRegister;", "Lcom/oplus/gallery/basebiz/dfm/ISharedAlbumRouterRegister;", "<init>", "()V", "sharedalbum_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class SharedAlbumRouterRegister implements ISharedAlbumRouterRegister {
    @Override // com.oplus.aiunit.vision.nka
    public final void a() {
        t6j t6j = u6j.f10683a;
        t6j.a(new v6j("router://shared_album/account_invite_fragment", "com.oplus.gallery.sharedalbumpage.ui.SharedAlbumAccountInviteFragment"));
        t6j.a(new v6j("router://shared_album/choose_fragment", "com.oplus.gallery.sharedalbumpage.ui.SharedAlbumChooseFragment"));
        t6j.a(new v6j("router://shared_album/tab_dynamic", "com.oplus.gallery.sharedalbumpage.ui.SharedAlbumDynamicFragment"));
        t6j.a(new v6j("router://shared_album/invite_list_fragment", "com.oplus.gallery.sharedalbumpage.ui.SharedAlbumInviteListFragment"));
        t6j.a(new v6j("router://shared_album/tab_home", "com.oplus.gallery.sharedalbumpage.ui.SharedAlbumListFragment"));
        t6j.a(new v6j("router://shared_album/main_activity", "com.oplus.gallery.sharedalbumpage.ui.SharedAlbumMainActivity"));
        t6j.a(new v6j("router://shared_album/tab_fragment", "com.oplus.gallery.sharedalbumpage.ui.SharedAlbumMainTabFragment"));
        t6j.a(new v6j("router://shared_album/member_list_fragment", "com.oplus.gallery.sharedalbumpage.ui.SharedAlbumMemberListFragment"));
        t6j.a(new v6j("router://shared_album/member_tab_fragment", "com.oplus.gallery.sharedalbumpage.ui.SharedAlbumMemberTabFragment"));
        t6j.a(new v6j("router://shared_album/setting_activity", "com.oplus.gallery.sharedalbumpage.ui.SharedAlbumSettingFragment"));
        t6j.a(new v6j("router://shared_album/timeline_fragment", "com.oplus.gallery.sharedalbumpage.ui.SharedAlbumTimelineFragment"));
    }

    @Override // com.oplus.aiunit.vision.nka
    public final void b() {
        u6j.b.a(new xn4("com.oplus.gallery.business_lib.api.ISharedAlbumPageDM", "com.oplus.gallery.sharedalbumpage.SharedAlbumPageDM"));
    }

    @Override // com.oplus.aiunit.vision.nka
    public final void c() {
        u6j.c.a(new k1b("com.oplus.gallery.sharedalbumpage.SharedAlbumModule", new String[]{"com.coloros.gallery3d", "com.oneplus.gallery"}, 100));
    }
}
