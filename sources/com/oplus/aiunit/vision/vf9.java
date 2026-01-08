package com.oplus.aiunit.vision;

import android.view.View;
import androidx.lifecycle.LifecycleOwnerKt;
import com.oplus.aiunit.vision.ld6;
import com.oplus.gallery.business_lib.onetouchshare.OneTouchShareController;
import com.oplus.gallery.pictureeditorpage.app.groupphoto.view.GroupPhotoStateView;
import com.oplus.gallery.pictureeditorpage.app.preview.section.PreviewPreCheckSection;
import com.oplus.gallery.sharepage.SendMediaFragment;
import com.oplus.gallery.sharepage.ShareGalleryAdapter;
import java.io.File;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.function.IOFunction;
import org.apache.commons.io.function.IOSupplier;
import org.apache.commons.io.input.SequenceReader;
import org.apache.commons.io.output.UncheckedFilterWriter;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class vf9 implements ld6.b, z9e, ShareGalleryAdapter.c, bkl, IOSupplier, IOFunction {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11234a;
    public final /* synthetic */ Object b;

    public /* synthetic */ vf9(Object obj, int i) {
        this.f11234a = i;
        this.b = obj;
    }

    @Override // com.oplus.gallery.sharepage.ShareGalleryAdapter.c
    public final void a(View view) {
        SendMediaFragment sendMediaFragment = (SendMediaFragment) this.b;
        int i = SendMediaFragment.j0;
        Intrinsics.checkNotNullParameter(sendMediaFragment, "this$0");
        Intrinsics.checkNotNullParameter(view, "<anonymous parameter 0>");
        sendMediaFragment.Q2();
        Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(sendMediaFragment), tfj.f(Dispatchers.INSTANCE), null, new owj(sendMediaFragment, false, true, null, null), 2, null);
        Set<fue> selectedItems = sendMediaFragment.M2().getSelectedItems();
        OneTouchShareController oneTouchShareController = sendMediaFragment.W;
        if (oneTouchShareController != null) {
            oneTouchShareController.j(selectedItems);
        }
    }

    @Override // org.apache.commons.io.function.IOFunction
    public final Object apply(Object obj) {
        return ((UncheckedFilterWriter) this.b).lambda$append$1((CharSequence) obj);
    }

    @Override // com.oplus.aiunit.vision.bkl
    public final Object get() {
        int i = this.f11234a;
        Object obj = this.b;
        switch (i) {
            case 3:
                return ((Exception) obj).toString();
            case 4:
                return FileUtils.lambda$sizeOfDirectoryAsBigInteger$16((File) obj);
            default:
                return SequenceReader.a((SequenceReader) obj);
        }
    }

    @Override // com.oplus.aiunit.vision.z9e
    public final void i(boolean z) {
        PreviewPreCheckSection previewPreCheckSection = (PreviewPreCheckSection) this.b;
        Intrinsics.checkNotNullParameter(previewPreCheckSection, "this$0");
        previewPreCheckSection.c.f12252a.f11863a = z;
        previewPreCheckSection.d.f12252a.f11863a = z;
        g4j d = previewPreCheckSection.b.g.d();
        if (d != null) {
            previewPreCheckSection.g.put(Integer.valueOf(d.f4417a), Boolean.valueOf(z));
        }
        Function1<? super Boolean, Unit> function1 = previewPreCheckSection.i;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(z));
        }
    }

    @Override // com.oplus.aiunit.vision.ld6.b
    public final void onAnimationEnd() {
        GroupPhotoStateView groupPhotoStateView = (GroupPhotoStateView) this.b;
        int i = GroupPhotoStateView.g;
        Intrinsics.checkNotNullParameter(groupPhotoStateView, "this$0");
        groupPhotoStateView.setVisibility(4);
    }
}
