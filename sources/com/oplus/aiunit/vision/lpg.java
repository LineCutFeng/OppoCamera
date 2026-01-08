package com.oplus.aiunit.vision;

import androidx.fragment.app.FragmentActivity;
import com.oplus.gallery.photo_page.ui.PhotoFragment;
import com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection;
import com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSectionMode;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoPagerSectionModeManager.kt */
@SourceDebugExtension({"SMAP\nPhotoPagerSectionModeManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPagerSectionModeManager.kt\ncom/oplus/gallery/photo_page/ui/section/photopagersection/PhotoPagerSectionModeManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,168:1\n1855#2,2:169\n*S KotlinDebug\n*F\n+ 1 PhotoPagerSectionModeManager.kt\ncom/oplus/gallery/photo_page/ui/section/photopagersection/PhotoPagerSectionModeManager\n*L\n133#1:169,2\n*E\n"})
/* loaded from: classes9.dex */
public final class lpg {

    /* renamed from: a  reason: collision with root package name */
    public static final ConcurrentHashMap<Integer, CopyOnWriteArrayList<Integer>> f6868a = new ConcurrentHashMap<>();
    public static final CopyOnWriteArrayList<vha> b = new CopyOnWriteArrayList<>();

    @JvmStatic
    public static final PhotoPagerSectionMode a(PhotoPagerSection photoPagerSection) {
        Intrinsics.checkNotNullParameter(photoPagerSection, "section");
        CopyOnWriteArrayList<Integer> copyOnWriteArrayList = f6868a.get(Integer.valueOf(b(photoPagerSection)));
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.size() <= 1) {
            return PhotoPagerSectionMode.SINGLE;
        }
        return PhotoPagerSectionMode.MULTIPLE;
    }

    @JvmStatic
    public static final int b(PhotoPagerSection photoPagerSection) {
        FragmentActivity activity = ((PhotoFragment) photoPagerSection.f13946a.w1()).getActivity();
        if (activity != null) {
            return activity.hashCode();
        }
        return 0;
    }
}
