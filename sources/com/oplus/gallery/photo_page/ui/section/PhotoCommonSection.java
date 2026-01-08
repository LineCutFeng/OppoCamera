package com.oplus.gallery.photo_page.ui.section;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipDescription;
import android.content.Context;
import android.net.Uri;
import android.view.DragEvent;
import android.view.View;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.adf;
import com.oplus.aiunit.vision.aoj;
import com.oplus.aiunit.vision.bdf;
import com.oplus.aiunit.vision.d0f;
import com.oplus.aiunit.vision.e7j;
import com.oplus.aiunit.vision.fdf;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.qxc;
import com.oplus.aiunit.vision.t0d;
import com.oplus.aiunit.vision.wcf;
import com.oplus.aiunit.vision.xcf;
import com.oplus.aiunit.vision.ycf;
import com.oplus.aiunit.vision.z1l;
import com.oplus.aiunit.vision.zcf;
import com.oplus.gallery.photo_page.R$id;
import com.oplus.gallery.photo_page.ui.AbstractPhotoSection;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel;
import com.oplus.gallery.photo_page.viewmodel.menucontrol.PhotoMenuControlViewModel;
import com.oplus.gallery.photo_page.viewmodel.menucontrol.a;
import com.oplus.gallery.photo_page.viewmodel.menucontrol.h;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoCommonSection.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/gallery/photo_page/ui/section/PhotoCommonSection;", "Lcom/oplus/gallery/photo_page/ui/AbstractPhotoSection;", "Landroid/view/View$OnDragListener;", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class PhotoCommonSection extends AbstractPhotoSection implements View.OnDragListener {
    public View d;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoCommonSection(aoj aoj) {
        super(aoj);
        Intrinsics.checkNotNullParameter(aoj, "sectionPage");
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void S(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(view, "view");
        this.d = view;
        view.setOnDragListener(this);
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void T() {
        View view = this.d;
        if (view != null) {
            view.setOnDragListener(null);
        }
    }

    @Override // android.view.View.OnDragListener
    public final boolean onDrag(View view, DragEvent dragEvent) {
        Integer num;
        Context context;
        Activity activity;
        boolean z;
        CharSequence charSequence;
        boolean z2;
        String str;
        CharSequence charSequence2;
        boolean z3;
        String str2;
        String str3;
        boolean z4;
        Uri uri;
        ClipData.Item itemAt;
        ClipDescription description;
        ClipDescription description2;
        ClipDescription description3;
        Map<Integer, a> map;
        a aVar;
        ClipDescription description4;
        if (dragEvent != null) {
            num = Integer.valueOf(dragEvent.getAction());
        } else {
            num = null;
        }
        if (num != null && num.intValue() == 1) {
            return true;
        }
        if (num != null && num.intValue() == 3) {
            if (view != null) {
                context = view.getContext();
            } else {
                context = null;
            }
            if (context instanceof Activity) {
                activity = (Activity) context;
            } else {
                activity = null;
            }
            if (activity == null || activity.isDestroyed()) {
                z = false;
            } else {
                z = true;
            }
            if (!z || activity.isFinishing()) {
                kg8.K("PhotoCommonSection", "<onDrag> ,filterData continue, activity is destroyed", null);
                return false;
            }
            ClipData clipData = dragEvent.getClipData();
            if (clipData == null || (description4 = clipData.getDescription()) == null) {
                charSequence = null;
            } else {
                charSequence = description4.getLabel();
            }
            if (Intrinsics.areEqual(charSequence, "galleryDrag") || activity.requestDragAndDropPermissions(dragEvent) != null) {
                fdf fdf = (fdf) D().X().a(fdf.class);
                fdf.getClass();
                Intrinsics.checkNotNullParameter(dragEvent, NotificationCompat.CATEGORY_EVENT);
                PhotoViewModel photoViewModel = fdf.c;
                qxc value = photoViewModel.L().p().getValue();
                if (value == null || (map = value.f) == null || (aVar = map.get(Integer.valueOf(R$id.action_edit))) == null) {
                    z2 = false;
                } else {
                    z2 = aVar.c;
                }
                if (!z2 || !(!Intrinsics.areEqual(photoViewModel.L().k, h.a.f))) {
                    kg8.P("PhotoCommonViewModel", null, wcf.INSTANCE, 2);
                } else {
                    qlc invoke = fdf.d.invoke(Integer.valueOf(e7j.g(photoViewModel.H())));
                    if (invoke != null) {
                        str = invoke.H();
                    } else {
                        str = null;
                    }
                    if (!t0d.j(str)) {
                        kg8.P("PhotoCommonViewModel", null, xcf.INSTANCE, 2);
                    } else {
                        ClipData clipData2 = dragEvent.getClipData();
                        if (clipData2 == null || (description3 = clipData2.getDescription()) == null) {
                            charSequence2 = null;
                        } else {
                            charSequence2 = description3.getLabel();
                        }
                        if (Intrinsics.areEqual(charSequence2, "galleryDrag")) {
                            kg8.P("PhotoCommonViewModel", null, ycf.INSTANCE, 2);
                        } else if (dragEvent.getClipData().getItemCount() != 1) {
                            kg8.P("PhotoCommonViewModel", null, zcf.INSTANCE, 2);
                        } else {
                            ClipData clipData3 = dragEvent.getClipData();
                            if (clipData3 == null || (description2 = clipData3.getDescription()) == null || description2.getMimeTypeCount() != 1) {
                                z3 = false;
                            } else {
                                z3 = true;
                            }
                            if (!z3) {
                                kg8.P("PhotoCommonViewModel", null, adf.INSTANCE, 2);
                            } else {
                                ClipData clipData4 = dragEvent.getClipData();
                                if (clipData4 == null || (description = clipData4.getDescription()) == null) {
                                    str2 = null;
                                } else {
                                    str2 = description.getMimeType(0);
                                }
                                if (!t0d.j(str2)) {
                                    kg8.P("PhotoCommonViewModel", null, bdf.INSTANCE, 2);
                                } else {
                                    PhotoInputArgumentsViewModel.DataSource value2 = photoViewModel.J().f.getValue();
                                    if (value2 != null) {
                                        str3 = value2.b;
                                    } else {
                                        str3 = null;
                                    }
                                    if (str3 == null || !d0f.b(z1l.f12809a, "toString(...)", str3)) {
                                        z4 = false;
                                    } else {
                                        z4 = true;
                                    }
                                    if (!z4) {
                                        ClipData clipData5 = dragEvent.getClipData();
                                        if (clipData5 == null || (itemAt = clipData5.getItemAt(0)) == null) {
                                            uri = null;
                                        } else {
                                            uri = itemAt.getUri();
                                        }
                                        fdf.g = uri;
                                        PhotoMenuControlViewModel.v(photoViewModel.L(), R$id.action_drop_picture_to_edit, false, null, 6);
                                        return true;
                                    }
                                }
                            }
                        }
                    }
                }
            } else {
                kg8.K("PhotoCommonSection", "<onDrag> ,drag event permissions could not be granted.", null);
                return false;
            }
        }
        return false;
    }
}
