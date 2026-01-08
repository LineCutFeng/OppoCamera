package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import androidx.media3.common.Player;
import androidx.media3.common.SimpleBasePlayer;
import androidx.media3.common.util.ListenerSet;
import androidx.webkit.internal.AssetHelper;
import androidx.window.embedding.EmbeddingAdapter;
import androidx.window.embedding.SplitPlaceholderRule;
import androidx.window.extensions.core.util.function.Predicate;
import com.coloros.gallery3d.app.tab.TabFragment;
import com.coui.appcompat.material.bottomnavigation.BottomNavigationView;
import com.coui.appcompat.segmentbutton.COUISegmentButtonLayout;
import com.oplus.aiunit.vision.a7l;
import com.oplus.aiunit.vision.fel;
import com.oplus.aiunit.vision.nd6;
import com.oplus.aiunit.vision.rtb;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection;
import com.oplus.gallery.photoeditor.editingvvm.olive.edit.engine.base.SizeChangeFrom;
import com.oplus.gallery.pictureeditorpage.app.enhance.OcrResultActivity;
import com.oua.util.OUAFileCipher;
import java.io.InputStream;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.function.IOSupplier;
import org.apache.commons.io.input.UncheckedFilterReader;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class mok implements ListenerSet.Event, Predicate, COUISegmentButtonLayout.OnSelectedSegmentChangeListener, fel.a, haa, BottomNavigationView.OnNavigationItemSelectedListener, nd6.a, jbe, fae, rtb.c, OUAFileCipher.Reader, IOSupplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f7263a;
    public final /* synthetic */ Object b;

    public /* synthetic */ mok(Object obj, int i) {
        this.f7263a = i;
        this.b = obj;
    }

    @Override // com.oplus.aiunit.vision.fae
    public final void a(long j, long j2) {
        t80 t80 = (t80) this.b;
        Intrinsics.checkNotNullParameter(t80, "this$0");
        t80.b.a(j, j2);
    }

    @Override // com.oplus.aiunit.vision.fel.a
    public final void b() {
        Activity activity = (Activity) this.b;
        Intrinsics.checkNotNullParameter(activity, "$activity");
        new a7l.a((Object) activity, new Bundle(), new pkh("router://setting/privacy_policy"), (Integer) null, (Bundle) null, false, false, (Function1) null, 504).a();
    }

    @Override // com.oplus.aiunit.vision.haa
    public final boolean check() {
        boolean z;
        jle jle = (jle) this.b;
        Intrinsics.checkNotNullParameter(jle, "this$0");
        Lazy lazy = yb.f12477a;
        m7a m7a = jle.b;
        Intrinsics.checkNotNullParameter(m7a, "configAbility");
        if (yb.b(m7a, (List) vp4.p.getValue()) || !csd.b(34)) {
            return false;
        }
        Boolean l6 = m7a.l6("is_realme_brand", false);
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(l6, bool)) {
            return yb.b(m7a, (List) vp4.C.getValue());
        }
        String R6 = m7a.R6("product_series", null);
        if (R6 == null) {
            R6 = "";
        }
        boolean a2 = qyj.a(R6, 1, 6, 7, 3, 2, 14, 4);
        boolean z2 = !Intrinsics.areEqual(m7a.l6("is_product_light", false), bool);
        if (!h01.f()) {
            if (bi8.c0() >= 33) {
                z = true;
            } else {
                z = false;
            }
            if (!z || !z2 || !a2) {
                return false;
            }
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.jbe
    public final void f(SizeChangeFrom sizeChangeFrom, int i, int i2) {
        r16.a((m16) this.b, sizeChangeFrom, i, i2);
    }

    @Override // org.apache.commons.io.function.IOSupplier
    public final Object get() {
        return ((UncheckedFilterReader) this.b).lambda$ready$6();
    }

    @Override // com.oplus.aiunit.vision.rtb.c
    public final void i() {
        ((de6) this.b).f3226a.j.f9614a = null;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        SimpleBasePlayer.lambda$updateStateAndInformListeners$54((SimpleBasePlayer.State) this.b, (Player.Listener) obj);
    }

    @Override // com.oplus.aiunit.vision.nd6.a
    public final void onAnimationEnd() {
        BaseEditingSection baseEditingSection = (BaseEditingSection) this.b;
        Intrinsics.checkNotNullParameter(baseEditingSection, "this$0");
        View view = baseEditingSection.d;
        if (view != null) {
            view.setVisibility(4);
        }
    }

    @Override // com.coui.appcompat.material.navigation.NavigationBarView.OnItemSelectedListener
    public final boolean onNavigationItemSelected(MenuItem menuItem) {
        int i = this.f7263a;
        Object obj = this.b;
        switch (i) {
            case 5:
                return wwf.a((zwf) obj, menuItem);
            default:
                OcrResultActivity ocrResultActivity = (OcrResultActivity) obj;
                int i2 = OcrResultActivity.F;
                ocrResultActivity.getClass();
                int itemId = menuItem.getItemId();
                if (itemId == R$id.navigation_share) {
                    EditText editText = ocrResultActivity.C;
                    if (editText == null) {
                        kg8.K("OcrResultActivity", "clickShare, mTextContent is null", null);
                        return true;
                    }
                    Editable text = editText.getText();
                    if (TextUtils.isEmpty(text)) {
                        kg8.K("OcrResultActivity", "clickShare, text === " + ((Object) text), null);
                        return true;
                    }
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType(AssetHelper.DEFAULT_MIME_TYPE);
                    intent.putExtra("android.intent.extra.TEXT", text.toString());
                    ocrResultActivity.startActivity(Intent.createChooser(intent, ""));
                    return true;
                } else if (itemId == R$id.navigation_copy) {
                    EditText editText2 = ocrResultActivity.C;
                    if (editText2 == null) {
                        kg8.K("OcrResultActivity", "clickCopy, mTextContent is null", null);
                        return true;
                    }
                    ClipData newPlainText = ClipData.newPlainText("", editText2.getText());
                    if (ocrResultActivity.D == null) {
                        ocrResultActivity.D = (ClipboardManager) ocrResultActivity.getSystemService("clipboard");
                    }
                    ClipboardManager clipboardManager = ocrResultActivity.D;
                    if (clipboardManager == null) {
                        return true;
                    }
                    clipboardManager.setPrimaryClip(newPlainText);
                    kim.g(R$string.picture3d_enhance_text_copyed);
                    return true;
                } else if (itemId == R$id.navigation_save_note) {
                    Editable text2 = ocrResultActivity.C.getText();
                    if (TextUtils.isEmpty(text2)) {
                        kg8.K("OcrResultActivity", "clickSaveNote, text === " + ((Object) text2), null);
                        return true;
                    } else if (!TextUtils.isEmpty(text2)) {
                        try {
                            OcrResultActivity.i0(ocrResultActivity, text2.toString());
                            return true;
                        } catch (ActivityNotFoundException e) {
                            kg8.o("OcrResultActivity", "clickSaveNote", e);
                            kim.g(R$string.picture3d_note_unload_tip);
                            return true;
                        }
                    } else {
                        kg8.K("OcrResultActivity", "text or activity is null", null);
                        return true;
                    }
                } else {
                    kg8.K("OcrResultActivity", "[setOnNavigationItemSelectedListener] itemId not expected", null);
                    return true;
                }
        }
    }

    @Override // com.coui.appcompat.segmentbutton.COUISegmentButtonLayout.OnSelectedSegmentChangeListener
    public final void onSelectedSegmentChange(int i, int i2, float f) {
        TabFragment tabFragment = (TabFragment) this.b;
        int i3 = TabFragment.f1;
        Intrinsics.checkNotNullParameter(tabFragment, "this$0");
        noa noa = tabFragment.Z0;
        if (noa != null) {
            noa.W0(i2);
        }
    }

    @Override // com.oua.util.OUAFileCipher.Reader
    public final int read(byte[] bArr) {
        return ((InputStream) this.b).read(bArr);
    }

    @Override // androidx.window.extensions.core.util.function.Predicate
    public final boolean test(Object obj) {
        return EmbeddingAdapter.translateSplitPlaceholderRule$lambda$10((SplitPlaceholderRule) this.b, (Intent) obj);
    }
}
