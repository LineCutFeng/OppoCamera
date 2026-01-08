package com.oplus.gallery.sharedalbumpage.ui.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.Layout;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import android.text.util.Rfc822Token;
import android.text.util.Rfc822Tokenizer;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.MultiAutoCompleteTextView;
import android.widget.TextView;
import androidx.annotation.XmlRes;
import androidx.core.app.NotificationCompat;
import com.coui.appcompat.edittext.COUIEditText;
import com.oplus.aiunit.vision.h31;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$xml;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.Typography;

/* compiled from: ChipEditText.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u00012\u00020\u0002:\u0004\u001d\u001e\u001f B\u0013\b\u0016\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017B\u001d\b\u0016\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u0016\u0010\u001aB'\b\u0016\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u0010¢\u0006\u0004\b\u0016\u0010\u001cJ\u0010\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003J\u0010\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007J\u0015\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eR\u0014\u0010\u0013\u001a\u00020\u00108CX\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006!"}, d2 = {"Lcom/oplus/gallery/sharedalbumpage/ui/widget/ChipEditText;", "Lcom/coui/appcompat/edittext/COUIEditText;", "Landroid/widget/TextView$OnEditorActionListener;", "Landroid/widget/MultiAutoCompleteTextView$Tokenizer;", "tokenizer", "", "setTokenizer", "Lcom/oplus/gallery/sharedalbumpage/ui/widget/ChipEditText$c;", "listener", "setChipClickListener", "", "Landroid/text/util/Rfc822Token;", "getTokenized", "()[Landroid/text/util/Rfc822Token;", "", "getCurrentInputText", "", "getChipId", "()I", "chipId", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", com.baidu.mapauto.auth.net.a.b, "b", "c", "d", "sharedalbum_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nChipEditText.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChipEditText.kt\ncom/oplus/gallery/sharedalbumpage/ui/widget/ChipEditText\n+ 2 Strings.kt\nkotlin/text/StringsKt__StringsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,544:1\n107#2:545\n79#2,22:546\n107#2:568\n79#2,22:569\n107#2:593\n79#2,22:594\n13309#3,2:591\n*S KotlinDebug\n*F\n+ 1 ChipEditText.kt\ncom/oplus/gallery/sharedalbumpage/ui/widget/ChipEditText\n*L\n207#1:545\n207#1:546,22\n239#1:568\n239#1:569,22\n511#1:593\n511#1:594,22\n487#1:591,2\n*E\n"})
/* loaded from: classes10.dex */
public final class ChipEditText extends COUIEditText implements TextView.OnEditorActionListener {
    public static final /* synthetic */ int e = 0;

    /* renamed from: a  reason: collision with root package name */
    public MultiAutoCompleteTextView.Tokenizer f15439a;
    public int b;
    public final h31 c;
    public final HashMap<String, String> d;

    /* compiled from: ChipEditText.kt */
    /* loaded from: classes10.dex */
    public abstract class a extends ImageSpan {
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Drawable drawable) {
            super(drawable);
            Intrinsics.checkNotNullParameter(drawable, "drawable");
        }

        public abstract void a(View view);

        @Override // android.text.style.CharacterStyle, android.text.style.ReplacementSpan
        public final void updateDrawState(TextPaint textPaint) {
            Intrinsics.checkNotNullParameter(textPaint, "ds");
            textPaint.setColor(textPaint.linkColor);
            textPaint.setUnderlineText(true);
        }
    }

    /* compiled from: ChipEditText.kt */
    /* loaded from: classes10.dex */
    public static final class b implements MultiAutoCompleteTextView.Tokenizer {
        @Override // android.widget.MultiAutoCompleteTextView.Tokenizer
        public final int findTokenEnd(CharSequence charSequence, int i) {
            boolean z;
            Intrinsics.checkNotNullParameter(charSequence, "text");
            int length = charSequence.length();
            while (i < length) {
                char charAt = charSequence.charAt(i);
                boolean z2 = false;
                if (charAt == ',' || charAt == '<') {
                    z = true;
                } else {
                    z = false;
                }
                if (z || charAt == '\"') {
                    z2 = true;
                }
                if (z2) {
                    return i;
                }
                i++;
            }
            return length;
        }

        @Override // android.widget.MultiAutoCompleteTextView.Tokenizer
        public final int findTokenStart(CharSequence charSequence, int i) {
            Intrinsics.checkNotNullParameter(charSequence, "text");
            int i2 = i;
            while (i2 > 0 && charSequence.charAt(i2 - 1) != ',') {
                i2--;
            }
            while (i2 < i && charSequence.charAt(i2) == ' ') {
                i2++;
            }
            return i2;
        }

        @Override // android.widget.MultiAutoCompleteTextView.Tokenizer
        public final CharSequence terminateToken(CharSequence charSequence) {
            Intrinsics.checkNotNullParameter(charSequence, "text");
            int length = charSequence.length();
            while (length > 0 && charSequence.charAt(length - 1) == ' ') {
                length--;
            }
            if (length > 0 && charSequence.charAt(length - 1) == ',') {
                return charSequence;
            }
            if (charSequence instanceof Spanned) {
                SpannableString spannableString = new SpannableString(((Object) charSequence) + ", ");
                TextUtils.copySpansFrom((Spanned) charSequence, 0, charSequence.length(), Object.class, spannableString, 0);
                return spannableString;
            }
            return ((Object) charSequence) + ", ";
        }
    }

    /* compiled from: ChipEditText.kt */
    /* loaded from: classes10.dex */
    public interface c {
    }

    /* compiled from: ChipEditText.kt */
    /* loaded from: classes10.dex */
    public final class d implements TextWatcher {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public d() {
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
            Intrinsics.checkNotNullParameter(editable, "s");
            ChipEditText chipEditText = ChipEditText.this;
            chipEditText.postDelayed(chipEditText.c, 100);
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            Intrinsics.checkNotNullParameter(charSequence, "s");
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            a[] aVarArr;
            boolean z;
            int i4;
            int i5;
            int i6;
            boolean z2;
            Intrinsics.checkNotNullParameter(charSequence, "s");
            if (i2 - i3 == 1) {
                ChipEditText chipEditText = ChipEditText.this;
                int selectionStart = chipEditText.getSelectionStart();
                Editable text = chipEditText.getText();
                a aVar = null;
                if (text != null) {
                    aVarArr = (a[]) text.getSpans(selectionStart, selectionStart, a.class);
                } else {
                    aVarArr = null;
                }
                if (aVarArr != null) {
                    if (aVarArr.length == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        Editable text2 = chipEditText.getText();
                        int length = aVarArr.length;
                        int i7 = Integer.MAX_VALUE;
                        int i8 = 0;
                        int i9 = 0;
                        for (int i10 = 0; i10 < length; i10++) {
                            if (text2 != null) {
                                i4 = text2.getSpanStart(aVarArr[i10]);
                            } else {
                                i4 = 0;
                            }
                            if (text2 != null) {
                                i5 = text2.getSpanEnd(aVarArr[i10]);
                            } else {
                                i5 = 0;
                            }
                            int i11 = i9 + 1;
                            if (text2 != null) {
                                i6 = text2.length();
                            } else {
                                i6 = 0;
                            }
                            if (i11 < i6) {
                                if (text2 == null || text2.charAt(i11) != ' ') {
                                    z2 = false;
                                } else {
                                    z2 = true;
                                }
                                if (z2) {
                                    i9 = i11;
                                }
                            }
                            if (i4 < i7) {
                                aVar = aVarArr[i10];
                                i7 = i4;
                                i8 = i7;
                                i9 = i5;
                            }
                        }
                        if (selectionStart > i8) {
                            if (text2 != null) {
                                text2.delete(i8, i9);
                            }
                            if (text2 != null) {
                                text2.removeSpan(aVar);
                            }
                        }
                    }
                }
            }
        }
    }

    public ChipEditText(Context context) {
        this(context, null);
    }

    public static String d(String str) {
        int i;
        int length = str.length() - 1;
        int i2 = 0;
        if (StringsKt__StringsKt.contains$default(str, (char) Typography.quote, false, 2, (Object) null)) {
            i = StringsKt__StringsKt.indexOf$default(str, (char) Typography.quote, 0, false, 4, (Object) null) + 1;
            length = StringsKt__StringsKt.indexOf$default(str, (char) Typography.quote, i, false, 4, (Object) null) - 1;
        } else {
            while (true) {
                if (str.charAt(i2) == ' ' || str.charAt(i2) == '<') {
                    i2++;
                }
            }
            while (true) {
                if (str.charAt(length) != ' ' && str.charAt(length) != ',' && str.charAt(length) != '>') {
                    break;
                }
                length--;
            }
            i = i2;
        }
        if (i > length) {
            return "";
        }
        String substring = str.substring(i, Math.min(length + 1, str.length()));
        Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
        return substring;
    }

    @XmlRes
    private final int getChipId() {
        return R$xml.chip_within_edit_text;
    }

    public final void a(int i, String str, String str2) {
        int i2;
        Intrinsics.checkNotNullParameter(str2, "number");
        if (str != null) {
            this.d.put(str2, str);
        }
        Intrinsics.checkNotNullParameter(str2, "chipText");
        Editable text = getText();
        if (text != null) {
            c();
            if (i < 0 || i >= text.length()) {
                Editable text2 = getText();
                if (text2 != null) {
                    i2 = text2.length();
                } else {
                    i2 = 0;
                }
                setSelection(i2);
                text.append((CharSequence) str2);
            } else {
                text.insert(i, str2);
            }
            c();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:57:0x00b6  */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x00e4  */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x0138  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean b(int r12, int r13, android.text.Editable r14) {
        /*
        // Method dump skipped, instructions count: 427
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.sharedalbumpage.ui.widget.ChipEditText.b(int, int, android.text.Editable):boolean");
    }

    public final boolean c() {
        int i;
        int i2 = 0;
        if (this.f15439a == null) {
            return false;
        }
        Editable text = getText();
        int selectionStart = getSelectionStart();
        MultiAutoCompleteTextView.Tokenizer tokenizer = this.f15439a;
        if (tokenizer != null) {
            i = tokenizer.findTokenStart(text, selectionStart);
        } else {
            i = 0;
        }
        MultiAutoCompleteTextView.Tokenizer tokenizer2 = this.f15439a;
        if (tokenizer2 != null) {
            i2 = tokenizer2.findTokenEnd(text, i);
        }
        return b(i, i2, text);
    }

    public final String getCurrentInputText() {
        int i;
        int i2;
        int i3;
        int i4;
        boolean z;
        Character ch = null;
        if (this.f15439a == null) {
            return null;
        }
        Editable text = getText();
        int selectionStart = getSelectionStart();
        MultiAutoCompleteTextView.Tokenizer tokenizer = this.f15439a;
        if (tokenizer != null) {
            i = tokenizer.findTokenStart(text, selectionStart);
        } else {
            i = 0;
        }
        MultiAutoCompleteTextView.Tokenizer tokenizer2 = this.f15439a;
        if (tokenizer2 != null) {
            i2 = tokenizer2.findTokenEnd(text, i);
        } else {
            i2 = 0;
        }
        if (text != null) {
            i3 = text.length();
        } else {
            i3 = 0;
        }
        int i5 = i2 + 1;
        if (i3 > i5) {
            if (text != null) {
                ch = Character.valueOf(text.charAt(i5));
            }
            if ((ch != null && ch.charValue() == ',') || (ch != null && ch.charValue() == ';')) {
                i2 = i5;
            }
        }
        String substring = String.valueOf(text).substring(i, i2);
        Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
        int length = substring.length() - 1;
        int i6 = 0;
        boolean z2 = false;
        while (i6 <= length) {
            if (!z2) {
                i4 = i6;
            } else {
                i4 = length;
            }
            if (Intrinsics.compare((int) substring.charAt(i4), 32) <= 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z2) {
                if (!z) {
                    z2 = true;
                } else {
                    i6++;
                }
            } else if (!z) {
                break;
            } else {
                length--;
            }
        }
        return substring.subSequence(i6, length + 1).toString();
    }

    public final Rfc822Token[] getTokenized() {
        Editable text = getText();
        if (text != null) {
            return Rfc822Tokenizer.tokenize(text);
        }
        return null;
    }

    @Override // com.coui.appcompat.edittext.COUIEditText, androidx.appcompat.widget.AppCompatEditText, android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        Intrinsics.checkNotNullParameter(editorInfo, "outAttrs");
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        int i = editorInfo.imeOptions;
        int i2 = i & 255;
        if ((i2 & 6) != 0) {
            editorInfo.imeOptions = (i ^ i2) | 6;
        }
        int i3 = editorInfo.imeOptions;
        if ((1073741824 & i3) != 0) {
            editorInfo.imeOptions = i3 & -1073741825;
        }
        editorInfo.actionId = 6;
        return onCreateInputConnection;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(textView, "view");
        int i2 = 0;
        if (i != 6 || !c()) {
            return false;
        }
        Editable text = getText();
        if (text != null) {
            i2 = text.length();
        }
        setSelection(i2);
        return true;
    }

    @Override // com.coui.appcompat.edittext.COUIEditText, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a[] aVarArr;
        int i;
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        int action = motionEvent.getAction();
        if (action == 1) {
            int x = ((int) motionEvent.getX()) - getTotalPaddingLeft();
            int y = ((int) motionEvent.getY()) - getTotalPaddingTop();
            int scrollX = getScrollX() + x;
            int scrollY = getScrollY() + y;
            Layout layout = getLayout();
            this.b = layout.getOffsetForHorizontal(layout.getLineForVertical(scrollY), (float) scrollX);
        }
        boolean onTouchEvent = super.onTouchEvent(motionEvent);
        if (action == 1) {
            Editable text = getText();
            if (text != null) {
                int i2 = this.b;
                aVarArr = (a[]) text.getSpans(i2, i2, a.class);
            } else {
                aVarArr = null;
            }
            if (aVarArr != null) {
                i = aVarArr.length;
            } else {
                i = 0;
            }
            if (!(i == 0 || aVarArr == null)) {
                a aVar = aVarArr[0];
                if (action == 1) {
                    aVar.a(this);
                }
                return true;
            }
        }
        return onTouchEvent;
    }

    /* JADX WARNING: Removed duplicated region for block: B:42:0x0086  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x0099  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x009e  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x00a1 A[SYNTHETIC] */
    @Override // com.coui.appcompat.edittext.COUIEditText
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void refresh() {
        /*
            r15 = this;
            android.text.Editable r0 = r15.getText()
            r1 = 0
            r2 = 0
            if (r0 == 0) goto L_0x001d
            android.text.Editable r3 = r15.getText()
            if (r3 == 0) goto L_0x0013
            int r3 = r3.length()
            goto L_0x0014
        L_0x0013:
            r3 = r2
        L_0x0014:
            java.lang.Class<com.oplus.gallery.sharedalbumpage.ui.widget.ChipEditText$a> r4 = com.oplus.gallery.sharedalbumpage.ui.widget.ChipEditText.a.class
            java.lang.Object[] r0 = r0.getSpans(r2, r3, r4)
            com.oplus.gallery.sharedalbumpage.ui.widget.ChipEditText$a[] r0 = (com.oplus.gallery.sharedalbumpage.ui.widget.ChipEditText.a[]) r0
            goto L_0x001e
        L_0x001d:
            r0 = r1
        L_0x001e:
            android.text.Editable r3 = r15.getText()
            if (r0 == 0) goto L_0x00b2
            int r4 = r0.length
            r5 = r2
        L_0x0026:
            if (r5 >= r4) goto L_0x00b2
            r6 = r0[r5]
            if (r3 == 0) goto L_0x0031
            int r7 = r3.getSpanStart(r6)
            goto L_0x0032
        L_0x0031:
            r7 = r2
        L_0x0032:
            if (r3 == 0) goto L_0x0039
            int r8 = r3.getSpanEnd(r6)
            goto L_0x003a
        L_0x0039:
            r8 = r2
        L_0x003a:
            if (r3 == 0) goto L_0x0041
            java.lang.CharSequence r8 = r3.subSequence(r7, r8)
            goto L_0x0042
        L_0x0041:
            r8 = r1
        L_0x0042:
            java.lang.String r8 = java.lang.String.valueOf(r8)
            java.lang.String r8 = d(r8)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            android.text.Editable r9 = r15.getText()
            if (r9 == 0) goto L_0x0058
            int r10 = r9.getSpanStart(r6)
            goto L_0x0059
        L_0x0058:
            r10 = r2
        L_0x0059:
            if (r9 == 0) goto L_0x0060
            int r11 = r9.getSpanEnd(r6)
            goto L_0x0061
        L_0x0060:
            r11 = r2
        L_0x0061:
            java.lang.String r9 = java.lang.String.valueOf(r9)
            java.lang.String r9 = r9.substring(r10, r11)
            java.lang.String r12 = "substring(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r12)
            android.text.util.Rfc822Token[] r9 = android.text.util.Rfc822Tokenizer.tokenize(r9)
            r12 = 1
            if (r9 == 0) goto L_0x0080
            int r13 = r9.length
            if (r13 != 0) goto L_0x007a
            r13 = r12
            goto L_0x007b
        L_0x007a:
            r13 = r2
        L_0x007b:
            if (r13 == 0) goto L_0x007e
            goto L_0x0080
        L_0x007e:
            r13 = r2
            goto L_0x0081
        L_0x0080:
            r13 = r12
        L_0x0081:
            java.lang.String r14 = ""
            if (r13 == 0) goto L_0x0086
            goto L_0x0093
        L_0x0086:
            r9 = r9[r2]
            java.lang.String r9 = r9.getAddress()
            if (r9 != 0) goto L_0x008f
            goto L_0x0090
        L_0x008f:
            r14 = r9
        L_0x0090:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r14)
        L_0x0093:
            android.text.Editable r9 = r15.getText()
            if (r9 == 0) goto L_0x009c
            r9.removeSpan(r6)
        L_0x009c:
            if (r9 == 0) goto L_0x00a1
            r9.replace(r10, r11, r14)
        L_0x00a1:
            int r6 = r8.length()
            int r6 = r6 + r7
            int r6 = r6 + r12
            android.text.Editable r8 = r15.getText()
            r15.b(r7, r6, r8)
            int r5 = r5 + 1
            goto L_0x0026
        L_0x00b2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.sharedalbumpage.ui.widget.ChipEditText.refresh():void");
    }

    @Override // android.widget.TextView
    public final void removeTextChangedListener(TextWatcher textWatcher) {
        Intrinsics.checkNotNullParameter(textWatcher, "watcher");
        super.removeTextChangedListener(textWatcher);
    }

    public final void setTokenizer(MultiAutoCompleteTextView.Tokenizer tokenizer) {
        this.f15439a = tokenizer;
    }

    public ChipEditText(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 16842862);
    }

    public ChipEditText(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.c = new h31(this, 10);
        this.d = new HashMap<>();
        setInputType(getInputType() | 524288);
        addTextChangedListener(new d());
        setOnEditorActionListener(this);
    }

    public final void setChipClickListener(c cVar) {
    }
}
