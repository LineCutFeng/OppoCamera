package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.DialogInterface;
import android.text.Editable;
import android.text.InputFilter;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import androidx.appcompat.app.AlertDialog;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.edittext.COUIEditText;
import com.coui.appcompat.edittext.COUIInputView;
import com.oplus.channel.client.utils.Constants;
import com.oplus.gallery.business_lib.sharedalbum.SharedAlbumResponse;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$id;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$string;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$style;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;

/* compiled from: SharedAlbumEditDialogHelper.kt */
@SourceDebugExtension({"SMAP\nSharedAlbumEditDialogHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedAlbumEditDialogHelper.kt\ncom/oplus/gallery/sharedalbumpage/view/SharedAlbumEditDialogHelper\n+ 2 TextView.kt\nandroidx/core/widget/TextViewKt\n*L\n1#1,263:1\n49#2:264\n65#2,16:265\n93#2,3:281\n*S KotlinDebug\n*F\n+ 1 SharedAlbumEditDialogHelper.kt\ncom/oplus/gallery/sharedalbumpage/view/SharedAlbumEditDialogHelper\n*L\n102#1:264\n102#1:265,16\n102#1:281,3\n*E\n"})
/* loaded from: classes10.dex */
public final class sck {

    /* renamed from: a  reason: collision with root package name */
    public static AlertDialog f9849a;

    public static void a(Context context, SharedAlbumResponse sharedAlbumResponse, String str, Function1 function1) {
        boolean z;
        Window window;
        COUIEditText editText;
        boolean z2;
        Button button;
        Button button2;
        boolean z3;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(function1, Constants.METHOD_CALLBACK);
        if (str == null || str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            ynm.c(kom.b, "2006021003", "2006021", null, false, new lhk(str), 12);
        }
        COUIAlertDialogBuilder cOUIAlertDialogBuilder = new COUIAlertDialogBuilder(context, R$style.SharedAlbumEditDialog);
        COUIInputView cOUIInputView = null;
        if (sharedAlbumResponse != null) {
            cOUIAlertDialogBuilder.mo84setTitle(R$string.shared_album_rename_album);
            cOUIAlertDialogBuilder.setPositiveButton(com.oplus.gallery.basebiz.R$string.common_save, (DialogInterface.OnClickListener) null);
        } else {
            cOUIAlertDialogBuilder.mo84setTitle(R$string.shared_album_new_album_share_title);
            cOUIAlertDialogBuilder.setPositiveButton(com.oplus.gallery.basebiz.R$string.base_album_selection_next, (DialogInterface.OnClickListener) null);
        }
        cOUIAlertDialogBuilder.setNegativeButton(com.oplus.gallery.basebiz.R$string.base_all_file_permission_refuse, (DialogInterface.OnClickListener) null);
        AlertDialog show = cOUIAlertDialogBuilder.show();
        f9849a = show;
        if (!(show == null || (button2 = show.getButton(-1)) == null)) {
            if (sharedAlbumResponse != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            button2.setEnabled(z3);
            button2.setOnClickListener(new View.OnClickListener(sharedAlbumResponse, str, function1) { // from class: com.oplus.aiunit.vision.nck
                public final /* synthetic */ SharedAlbumResponse b;
                public final /* synthetic */ String c;
                public final /* synthetic */ Function1 d;

                {
                    this.b = r2;
                    this.c = r3;
                    this.d = r4;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    Editable editable;
                    String str2;
                    String obj;
                    COUIEditText editText2;
                    AlertDialog alertDialog = AlertDialog.this;
                    SharedAlbumResponse sharedAlbumResponse2 = this.b;
                    String str3 = this.c;
                    Function1 function12 = this.d;
                    Intrinsics.checkNotNullParameter(function12, "$callback");
                    COUIInputView cOUIInputView2 = (COUIInputView) alertDialog.findViewById(R$id.input_first);
                    String str4 = null;
                    if (cOUIInputView2 == null || (editText2 = cOUIInputView2.getEditText()) == null) {
                        editable = null;
                    } else {
                        editable = editText2.getText();
                    }
                    if (editable == null || (obj = editable.toString()) == null || (str2 = StringsKt.trim((CharSequence) obj).toString()) == null) {
                        str2 = "";
                    }
                    boolean z4 = true;
                    if (str2.length() != 0) {
                        z4 = false;
                    }
                    if (!z4) {
                        if (sharedAlbumResponse2 != null) {
                            str4 = sharedAlbumResponse2.getAlbumName();
                        }
                        if (Intrinsics.areEqual(str2, str4)) {
                            alertDialog.dismiss();
                            function12.invoke(sharedAlbumResponse2);
                        } else if (!NetworkMonitor.c()) {
                            if (sharedAlbumResponse2 == null) {
                                kim.g(R$string.shared_album_no_network_next);
                            } else {
                                kim.g(R$string.shared_album_no_network_save);
                            }
                        } else if (NetworkMonitor.d) {
                            Button button3 = alertDialog.getButton(-1);
                            if (button3 != null) {
                                button3.setEnabled(false);
                                button3.setText(R$string.shared_album_is_submitting);
                            }
                            Button button4 = alertDialog.getButton(-2);
                            if (button4 != null) {
                                button4.setEnabled(false);
                            }
                            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, null, null, new qck(sharedAlbumResponse2, str2, alertDialog, str3, function12, null), 3, null);
                        } else if (sharedAlbumResponse2 == null) {
                            kim.g(R$string.shared_album_network_error_next);
                        } else {
                            kim.g(R$string.shared_album_network_error_save);
                        }
                    }
                }
            });
        }
        if (!(show == null || (button = show.getButton(-2)) == null)) {
            button.setOnClickListener(new View.OnClickListener(str) { // from class: com.oplus.aiunit.vision.ock
                public final /* synthetic */ String b;

                {
                    this.b = r2;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    boolean z4;
                    AlertDialog.this.dismiss();
                    String str2 = this.b;
                    if (str2 == null || str2.length() == 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (!z4) {
                        tt0.h("2006021004", new mhk(str2, TrackHelper.KEY_CANCEL, ""));
                    }
                }
            });
        }
        AlertDialog alertDialog = f9849a;
        if (alertDialog != null) {
            cOUIInputView = (COUIInputView) alertDialog.findViewById(R$id.input_first);
        }
        if (!(cOUIInputView == null || (editText = cOUIInputView.getEditText()) == null)) {
            if (sharedAlbumResponse != null) {
                String albumName = sharedAlbumResponse.getAlbumName();
                if (albumName == null || albumName.length() == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!z2) {
                    String albumName2 = sharedAlbumResponse.getAlbumName();
                    Intrinsics.checkNotNull(albumName2);
                    int length = albumName2.length();
                    CharSequence charSequence = albumName2;
                    if (length > 15) {
                        charSequence = albumName2.subSequence(0, 15);
                    }
                    editText.setText(charSequence);
                    editText.setSelection(charSequence.length());
                }
            }
            String string = alertDialog.getContext().getString(com.oplus.gallery.basebiz.R$string.common_toast_file_name_illegal);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            jyl.a(editText, new fyl(string));
            jyl.a(editText, new eyl(alertDialog.getContext().getResources().getString(com.oplus.gallery.basebiz.R$string.common_invalid_character) + "\n \\ / : * ? \" < > |"));
            jyl.a(editText, new InputFilter.LengthFilter(15));
            editText.addTextChangedListener(new pck(alertDialog));
            editText.setFocusable(true);
            editText.requestFocus();
        }
        AlertDialog alertDialog2 = f9849a;
        if (alertDialog2 != null && (window = alertDialog2.getWindow()) != null) {
            window.setSoftInputMode(5);
        }
    }
}
