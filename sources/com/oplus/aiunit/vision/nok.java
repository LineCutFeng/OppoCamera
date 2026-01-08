package com.oplus.aiunit.vision;

import android.graphics.RectF;
import android.view.MenuItem;
import androidx.appcompat.widget.Toolbar;
import androidx.media3.common.Player;
import androidx.media3.common.SimpleBasePlayer;
import androidx.media3.common.util.ListenerSet;
import com.oplus.aiunit.vision.dda;
import com.oplus.gallery.photoeditor.common.drawable.EditableDrawable;
import com.oplus.gallery.pictureeditorpage.app.sticker.ui.StickerView;
import com.oua.util.IOStreamUtil;
import com.oua.util.OUAFileCipher;
import java.io.ByteArrayOutputStream;
import java.nio.CharBuffer;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.function.IOFunction;
import org.apache.commons.io.input.UncheckedFilterReader;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class nok implements ListenerSet.Event, haa, dda.e, Toolbar.OnMenuItemClickListener, EditableDrawable.a, OUAFileCipher.Writer, IOFunction {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f7685a;

    public /* synthetic */ nok(Object obj) {
        this.f7685a = obj;
    }

    @Override // org.apache.commons.io.function.IOFunction
    public final Object apply(Object obj) {
        return ((UncheckedFilterReader) this.f7685a).lambda$read$5((CharBuffer) obj);
    }

    @Override // com.oplus.aiunit.vision.haa
    public final boolean check() {
        boolean z;
        jle jle = (jle) this.f7685a;
        Intrinsics.checkNotNullParameter(jle, "this$0");
        if (!csd.b(34)) {
            return false;
        }
        Boolean l6 = jle.b.l6("is_oneplus_brand", false);
        if (l6 != null) {
            z = l6.booleanValue();
        } else {
            z = false;
        }
        if (!z || jle.Q() || jle.O0()) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.gallery.photoeditor.common.drawable.EditableDrawable.a
    public final RectF f() {
        StickerView stickerView = (StickerView) this.f7685a;
        int i = StickerView.G;
        Intrinsics.checkNotNullParameter(stickerView, "this$0");
        cy8 cy8 = stickerView.c;
        if (cy8 != null) {
            return cy8.q();
        }
        return null;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        SimpleBasePlayer.lambda$updateStateAndInformListeners$28((SimpleBasePlayer.State) this.f7685a, (Player.Listener) obj);
    }

    @Override // androidx.appcompat.widget.Toolbar.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem menuItem) {
        axf axf = (axf) this.f7685a;
        Intrinsics.checkNotNullParameter(axf, "this$0");
        pia pia = axf.b;
        if (pia == null) {
            return true;
        }
        Intrinsics.checkNotNull(menuItem);
        pia.c(menuItem);
        return true;
    }

    @Override // com.oua.util.OUAFileCipher.Writer
    public final void write(byte[] bArr) {
        IOStreamUtil.writeBytes((ByteArrayOutputStream) this.f7685a, bArr);
    }
}
