package com.oplus.gallery.searchpage.ui;

import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.app.SearchableInfo;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.ArrayMap;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.widget.AutoCompleteTextView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.MainThread;
import androidx.annotation.Nullable;
import androidx.appcompat.R;
import androidx.appcompat.widget.AppCompatAutoCompleteTextView;
import androidx.core.content.res.ResourcesCompat;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.pressfeedback.COUIPressFeedbackHelper;
import com.oplus.aiunit.vision.c21;
import com.oplus.aiunit.vision.gnj;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.ogj;
import com.oplus.dmp.sdk.aiask.AIAskManager;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.foundation.ui.R$attr;
import com.oplus.gallery.foundation.ui.R$style;
import com.oplus.gallery.searchpage.R$dimen;
import com.oplus.gallery.searchpage.R$drawable;
import com.oplus.gallery.searchpage.R$id;
import com.oplus.gallery.searchpage.R$layout;
import com.oplus.gallery.searchpage.SearchActivity;
import com.oplus.gallery.searchpage.SearchResultFragment;
import com.oplus.gallery.searchpage.b;
import com.oplus.gallery.searchpage.ui.SearchView;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Consumer;

/* loaded from: classes10.dex */
public class SearchView extends LinearLayout {
    public static final /* synthetic */ int W;
    public String A;
    public CharSequence B;
    public boolean C;
    public SearchableInfo D;
    public Bundle E;
    public final float F;
    public final int G;
    public final int H;
    public final int O;
    public final int P;
    public final int Q;
    public final int R;
    public boolean S;
    public String[] T;
    public final a U;
    public ArrayList V;

    /* renamed from: a */
    public final SearchAutoComplete f15382a;
    public final View b;
    public final View c;
    public final View d;
    public final ImageView e;
    public final ImageView f;
    public final ImageView g;
    public final LinearLayout h;
    public final Intent i;
    public final Intent j;
    public final ArrayMap k;
    public l l;
    public final Rect m;
    public final Rect n;
    public final int[] o;
    public final int[] p;
    public i q;
    public h r;
    public View.OnFocusChangeListener s;
    public SearchActivity.a t;
    public boolean u;
    public boolean v;
    public CharSequence w;
    public boolean x;
    public int y;
    public boolean z;

    /* loaded from: classes10.dex */
    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        boolean mIsIconified;

        /* loaded from: classes10.dex */
        public class a implements Parcelable.Creator<SavedState> {
            @Override // android.os.Parcelable.Creator
            public final SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // java.lang.Object
        public String toString() {
            StringBuilder sb = new StringBuilder("SearchView.SavedState{");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append(" isIconified=");
            return c21.b(sb, this.mIsIconified, "}");
        }

        @Override // android.view.View.BaseSavedState, android.os.Parcelable, android.view.AbsSavedState
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeValue(Boolean.valueOf(this.mIsIconified));
        }

        public SavedState(Parcel parcel) {
            super(parcel);
            this.mIsIconified = ((Boolean) parcel.readValue(null)).booleanValue();
        }
    }

    /* loaded from: classes10.dex */
    public class a implements Runnable {
        public a() {
            SearchView.this = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            SearchView.this.l();
        }
    }

    /* loaded from: classes10.dex */
    public class b implements View.OnClickListener {
        public b() {
            SearchView.this = r1;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            String str;
            SearchView searchView = SearchView.this;
            if (view == searchView.f) {
                searchView.g();
            } else if (view == searchView.e) {
                searchView.h();
            } else if (view == searchView.g) {
                SearchableInfo searchableInfo = searchView.D;
                if (searchableInfo != null) {
                    try {
                        if (searchableInfo.getVoiceSearchLaunchWebSearch()) {
                            Intent intent = new Intent(searchView.i);
                            ComponentName searchActivity = searchableInfo.getSearchActivity();
                            if (searchActivity == null) {
                                str = null;
                            } else {
                                str = searchActivity.flattenToShortString();
                            }
                            intent.putExtra("calling_package", str);
                            searchView.getContext().startActivity(intent);
                        } else if (searchableInfo.getVoiceSearchLaunchRecognizer()) {
                            searchView.getContext().startActivity(searchView.d(searchView.j, searchableInfo));
                        }
                    } catch (ActivityNotFoundException unused) {
                        kg8.n("SearchView", "Could not find voice search activity");
                    }
                }
            } else if (view == searchView.f15382a) {
                searchView.getClass();
            }
        }
    }

    /* loaded from: classes10.dex */
    public class c implements TextView.OnEditorActionListener {
        public c() {
            SearchView.this = r1;
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
            SearchView.this.h();
            return true;
        }
    }

    /* loaded from: classes10.dex */
    public class e implements View.OnKeyListener {
        public e() {
            SearchView.this = r1;
        }

        @Override // android.view.View.OnKeyListener
        public final boolean onKey(View view, int i, KeyEvent keyEvent) {
            SearchView searchView = SearchView.this;
            SearchAutoComplete searchAutoComplete = searchView.f15382a;
            if (searchAutoComplete == null) {
                return false;
            }
            int selectionStart = searchAutoComplete.getSelectionStart();
            SearchAutoComplete searchAutoComplete2 = searchView.f15382a;
            int selectionEnd = searchAutoComplete2.getSelectionEnd();
            if (i != 67 || keyEvent.getAction() != 0 || selectionStart != 0 || selectionEnd != 0) {
                return false;
            }
            if (searchAutoComplete2 == null) {
                kg8.o("SearchView", "removeSeachView--mSearchSrcTextView is null", null);
            } else {
                SearchActivity.a aVar = searchView.t;
                if (aVar != null) {
                    ((com.oplus.gallery.searchpage.b) aVar).f15363a.S.A0 = null;
                }
                LinearLayout linearLayout = searchView.h;
                if (linearLayout.getChildCount() > 0) {
                    linearLayout.removeViewAt(linearLayout.getChildCount() - 1);
                }
                ArrayList arrayList = searchView.V;
                if (arrayList != null && arrayList.size() > 0) {
                    ArrayList arrayList2 = searchView.V;
                    arrayList2.remove(arrayList2.size() - 1);
                }
                searchView.i(searchView.e(searchAutoComplete2.getText()));
                searchView.S = true;
            }
            return true;
        }
    }

    /* loaded from: classes10.dex */
    public class f {

        /* renamed from: a */
        public final CharSequence f15390a;
        public int b;

        public f(CharSequence charSequence) {
            this.f15390a = charSequence;
        }

        public final String toString() {
            return "KeywordItem: text = " + ((Object) this.f15390a);
        }
    }

    /* loaded from: classes10.dex */
    public interface g {
    }

    /* loaded from: classes10.dex */
    public interface h {
    }

    /* loaded from: classes10.dex */
    public interface i {
    }

    /* loaded from: classes10.dex */
    public interface j {
    }

    /* loaded from: classes10.dex */
    public interface k {
    }

    /* loaded from: classes10.dex */
    public static class l extends TouchDelegate {

        /* renamed from: a */
        public final View f15391a;
        public final Rect b;
        public final Rect c;
        public final Rect d;
        public final int e;
        public boolean f;

        public l(Rect rect, Rect rect2, SearchAutoComplete searchAutoComplete) {
            super(rect, searchAutoComplete);
            int scaledTouchSlop = ViewConfiguration.get(searchAutoComplete.getContext()).getScaledTouchSlop();
            this.e = scaledTouchSlop;
            Rect rect3 = new Rect();
            this.b = rect3;
            Rect rect4 = new Rect();
            this.d = rect4;
            Rect rect5 = new Rect();
            this.c = rect5;
            rect3.set(rect);
            rect4.set(rect);
            int i = -scaledTouchSlop;
            rect4.inset(i, i);
            rect5.set(rect2);
            this.f15391a = searchAutoComplete;
        }

        @Override // android.view.TouchDelegate
        public final boolean onTouchEvent(MotionEvent motionEvent) {
            boolean z;
            boolean z2;
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            int action = motionEvent.getAction();
            boolean z3 = true;
            if (action != 0) {
                if (action == 1 || action == 2) {
                    z2 = this.f;
                    if (z2 && !this.d.contains(x, y)) {
                        z3 = z2;
                        z = false;
                    }
                } else {
                    if (action == 3) {
                        z2 = this.f;
                        this.f = false;
                    }
                    z = true;
                    z3 = false;
                }
                z3 = z2;
                z = true;
            } else {
                if (this.b.contains(x, y)) {
                    this.f = true;
                    z = true;
                }
                z = true;
                z3 = false;
            }
            if (!z3) {
                return false;
            }
            Rect rect = this.c;
            View view = this.f15391a;
            if (!z || rect.contains(x, y)) {
                motionEvent.setLocation((float) (x - rect.left), (float) (y - rect.top));
            } else {
                motionEvent.setLocation((float) (view.getWidth() / 2), (float) (view.getHeight() / 2));
            }
            return view.dispatchTouchEvent(motionEvent);
        }
    }

    public SearchView(Context context) {
        this(context, null);
    }

    private int getPreferredHeight() {
        return getContext().getResources().getDimensionPixelSize(R$dimen.search_view_preferred_height);
    }

    private int getPreferredWidth() {
        return getContext().getResources().getDimensionPixelSize(R$dimen.search_view_preferred_width);
    }

    private void setQuery(CharSequence charSequence) {
        int i2;
        if (TextUtils.isEmpty(charSequence)) {
            i2 = 0;
        } else {
            i2 = charSequence.length();
        }
        this.f15382a.setSelection(i2);
    }

    public final void a(ArrayList arrayList) {
        Context context = getContext();
        if (context == null || arrayList.isEmpty()) {
            kg8.o("SearchView", "addWordLayout--words or context or layout is empty", null);
            return;
        }
        this.C = false;
        c();
        this.V = new ArrayList(arrayList);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            CharSequence charSequence = (CharSequence) it.next();
            if (!TextUtils.isEmpty(charSequence)) {
                TextView textView = new TextView(context);
                textView.setForceDarkAllowed(false);
                textView.setText(charSequence);
                textView.setGravity(17);
                textView.setTextAppearance(R$style.gTextAppearanceDescription);
                textView.setTextColor(COUIContextUtil.getAttrColor(context, R$attr.gColorPrimaryNeutral));
                textView.setTextSize(0, this.F);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                layoutParams.setMarginEnd(this.P);
                textView.setLayoutParams(layoutParams);
                textView.setMaxWidth(this.Q);
                textView.setSingleLine();
                textView.setEllipsize(TextUtils.TruncateAt.END);
                textView.setHeight(this.R);
                int i2 = this.G;
                int i3 = this.H;
                textView.setPaddingRelative(i2, i3, i2, i3);
                textView.setBackgroundResource(R$drawable.search_word_text_background);
                f fVar = new f(charSequence);
                this.k.put(charSequence.toString(), fVar);
                Drawable drawable = ResourcesCompat.getDrawable(getResources(), R$drawable.search_ic_search_item_clear, context.getTheme());
                if (drawable != null) {
                    drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
                    fVar.b = drawable.getIntrinsicWidth();
                    textView.setCompoundDrawablePadding(this.O);
                    textView.setCompoundDrawablesRelative(null, null, drawable, null);
                }
                textView.setOnTouchListener(new View.OnTouchListener(new COUIPressFeedbackHelper(textView, 2), charSequence) { // from class: com.oplus.aiunit.vision.wmj
                    public final /* synthetic */ COUIPressFeedbackHelper b;
                    public final /* synthetic */ CharSequence c;

                    {
                        this.b = r2;
                        this.c = r3;
                    }

                    @Override // android.view.View.OnTouchListener
                    public final boolean onTouch(View view, MotionEvent motionEvent) {
                        boolean z;
                        int i4 = SearchView.W;
                        SearchView searchView = SearchView.this;
                        searchView.getClass();
                        bt7.b(this.b, motionEvent);
                        if (motionEvent.getAction() == 1) {
                            CharSequence charSequence2 = this.c;
                            String charSequence3 = charSequence2.toString();
                            ArrayMap arrayMap = searchView.k;
                            SearchView.f fVar2 = (SearchView.f) arrayMap.get(charSequence3);
                            if (fVar2 != null) {
                                int i5 = fVar2.b + searchView.G + searchView.O;
                                if (searchView.getResources().getConfiguration().getLayoutDirection() != 1 ? motionEvent.getX() < ((float) (view.getWidth() - i5)) : motionEvent.getX() > ((float) i5)) {
                                    z = false;
                                } else {
                                    z = true;
                                }
                                if (z) {
                                    arrayMap.remove(charSequence2.toString());
                                    searchView.h.removeView(view);
                                    searchView.V.remove(charSequence2);
                                    SearchActivity.a aVar = searchView.t;
                                    if (aVar != null) {
                                        ((b) aVar).f15363a.S.A0 = null;
                                    }
                                    searchView.i(searchView.getEditTextString());
                                }
                            }
                        }
                        return true;
                    }
                });
                this.h.addView(textView);
            }
        }
        kg8.e("SearchView", "setWordLayoutState: ", null);
        this.S = false;
        SearchAutoComplete searchAutoComplete = this.f15382a;
        searchAutoComplete.setText("");
        searchAutoComplete.setHint("");
    }

    public final void b() {
        kg8.d("SearchView", "cleanSearchView: ");
        SearchAutoComplete searchAutoComplete = this.f15382a;
        if (searchAutoComplete != null) {
            this.r = null;
            this.T = null;
            c();
            searchAutoComplete.setText("");
            this.S = true;
            k();
        }
    }

    public final void c() {
        LinearLayout linearLayout = this.h;
        if (linearLayout != null) {
            kg8.o("SearchView", "cleanWordLayout--record： " + linearLayout.getChildCount(), null);
            if (linearLayout.getChildCount() > 0) {
                SearchActivity.a aVar = this.t;
                if (aVar != null) {
                    ((com.oplus.gallery.searchpage.b) aVar).f15363a.S.A0 = null;
                }
                linearLayout.removeAllViews();
                this.S = true;
                this.f15382a.setHint(this.w);
                this.V = null;
            }
        }
        this.k.clear();
    }

    @Override // android.view.View, android.view.ViewGroup
    public final void clearFocus() {
        this.x = true;
        super.clearFocus();
        SearchAutoComplete searchAutoComplete = this.f15382a;
        searchAutoComplete.clearFocus();
        searchAutoComplete.setImeVisibility(false);
        this.x = false;
    }

    @SuppressLint({"PendingIntentDetector"})
    public final Intent d(Intent intent, SearchableInfo searchableInfo) {
        String str;
        String str2;
        String str3;
        int i2;
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        Intent intent2 = new Intent("android.intent.action.SEARCH");
        intent2.setComponent(searchActivity);
        PendingIntent activity = PendingIntent.getActivity(getContext(), 0, intent2, 1140850688);
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.E;
        if (bundle2 != null) {
            bundle.putParcelable("app_data", bundle2);
        }
        Intent intent3 = new Intent(intent);
        Resources resources = getResources();
        if (searchableInfo.getVoiceLanguageModeId() != 0) {
            str = resources.getString(searchableInfo.getVoiceLanguageModeId());
        } else {
            str = "free_form";
        }
        String str4 = null;
        if (searchableInfo.getVoicePromptTextId() != 0) {
            str2 = resources.getString(searchableInfo.getVoicePromptTextId());
        } else {
            str2 = null;
        }
        if (searchableInfo.getVoiceLanguageId() != 0) {
            str3 = resources.getString(searchableInfo.getVoiceLanguageId());
        } else {
            str3 = null;
        }
        if (searchableInfo.getVoiceMaxResults() != 0) {
            i2 = searchableInfo.getVoiceMaxResults();
        } else {
            i2 = 1;
        }
        intent3.putExtra("android.speech.extra.LANGUAGE_MODEL", str);
        intent3.putExtra("android.speech.extra.PROMPT", str2);
        intent3.putExtra("android.speech.extra.LANGUAGE", str3);
        intent3.putExtra("android.speech.extra.MAX_RESULTS", i2);
        if (searchActivity != null) {
            str4 = searchActivity.flattenToShortString();
        }
        intent3.putExtra("calling_package", str4);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT", activity);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT_BUNDLE", bundle);
        return intent3;
    }

    @MainThread
    public final StringBuilder e(CharSequence charSequence) {
        StringBuilder sb = new StringBuilder();
        LinearLayout linearLayout = this.h;
        if (linearLayout != null) {
            for (int i2 = 0; i2 < linearLayout.getChildCount(); i2++) {
                TextView textView = (TextView) linearLayout.getChildAt(i2);
                if (textView != null) {
                    sb.append(textView.getText());
                }
            }
        }
        if (!TextUtils.isEmpty(charSequence)) {
            if (sb.length() > 0) {
                sb.append(SysPerformanceCollector.APP_CPU_INFO_SEPARATOR);
            }
            sb.append(charSequence);
        }
        return sb;
    }

    public final boolean f() {
        LinearLayout linearLayout = this.h;
        if (linearLayout == null) {
            kg8.n("SearchView", "hasWordLayout--mSearchWordLayout is null ");
            return false;
        } else if (linearLayout.getChildCount() > 0) {
            return true;
        } else {
            return false;
        }
    }

    public final void g() {
        SearchAutoComplete searchAutoComplete = this.f15382a;
        if (!TextUtils.isEmpty(searchAutoComplete.getText())) {
            searchAutoComplete.setText("");
            searchAutoComplete.requestFocus();
            searchAutoComplete.setImeVisibility(true);
        } else if (this.u) {
            clearFocus();
            o(true);
        }
        b();
    }

    @Override // android.widget.LinearLayout, android.view.View, android.view.ViewGroup
    public CharSequence getAccessibilityClassName() {
        return SearchView.class.getName();
    }

    @MainThread
    public String getEditTextString() {
        SearchAutoComplete searchAutoComplete = this.f15382a;
        if (searchAutoComplete != null) {
            return e(searchAutoComplete.getText().toString()).toString();
        }
        kg8.o("SearchView", "getEditTextString--mSearchSrcTextView is null", null);
        return "";
    }

    public int getImeOptions() {
        return this.f15382a.getImeOptions();
    }

    public int getInputType() {
        return this.f15382a.getInputType();
    }

    public int getMaxWidth() {
        return this.y;
    }

    public CharSequence getOldQueryText() {
        return this.A;
    }

    public CharSequence getQuery() {
        return this.f15382a.getText();
    }

    @Nullable
    public CharSequence getQueryHint() {
        CharSequence charSequence = this.w;
        if (charSequence != null) {
            return charSequence;
        }
        SearchableInfo searchableInfo = this.D;
        if (searchableInfo == null || searchableInfo.getHintId() == 0) {
            return null;
        }
        return getContext().getText(this.D.getHintId());
    }

    public AutoCompleteTextView getSearchAutoComplete() {
        return this.f15382a;
    }

    public List<CharSequence> getWords() {
        return this.V;
    }

    public final void h() {
        SearchAutoComplete searchAutoComplete = this.f15382a;
        Editable text = searchAutoComplete.getText();
        if (text != null && TextUtils.getTrimmedLength(text) > 0) {
            i iVar = this.q;
            if (iVar != null) {
                ((SearchActivity) iVar).F0(text.toString());
                return;
            }
            if (this.D != null) {
                String charSequence = text.toString();
                Intent intent = new Intent("android.intent.action.SEARCH");
                intent.addFlags(268435456);
                intent.putExtra("user_query", this.B);
                if (charSequence != null) {
                    intent.putExtra(AIAskManager.KEY_QUERY, charSequence);
                }
                Bundle bundle = this.E;
                if (bundle != null) {
                    intent.putExtra("app_data", bundle);
                }
                intent.setComponent(this.D.getSearchActivity());
                getContext().startActivity(intent);
            }
            searchAutoComplete.setImeVisibility(false);
        }
    }

    public final void i(CharSequence charSequence) {
        int i2;
        String[] strArr;
        ArrayList arrayList;
        kg8.e("SearchView", "onTextChanged() called with: s = [" + ((Object) charSequence) + "]", null);
        SearchAutoComplete searchAutoComplete = this.f15382a;
        if (searchAutoComplete == null) {
            kg8.o("SearchView", "onTextChanged--mSearchSrcTextView is null", null);
            return;
        }
        Editable text = searchAutoComplete.getText();
        String charSequence2 = charSequence.toString();
        this.B = text;
        boolean z = true;
        ImageView imageView = this.e;
        imageView.setVisibility(8);
        boolean z2 = !(!TextUtils.isEmpty(text));
        if (!this.z || this.v || !z2) {
            i2 = 8;
        } else {
            imageView.setVisibility(8);
            i2 = 0;
        }
        this.g.setVisibility(i2);
        k();
        n();
        if (this.A.toString().trim().equals(charSequence2.trim()) && (arrayList = this.V) != null && !arrayList.isEmpty()) {
            z = false;
        }
        this.C = z;
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList2 = this.V;
        if (arrayList2 != null) {
            arrayList2.forEach(new Consumer(sb) { // from class: com.oplus.aiunit.vision.ymj

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ StringBuilder f12617a;

                {
                    this.f12617a = r1;
                }

                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    int i3 = SearchView.W;
                    this.f12617a.append((CharSequence) obj);
                }
            });
            if (charSequence2.trim().equals(sb.toString())) {
                this.C = false;
            }
        }
        h hVar = this.r;
        if (hVar != null && (strArr = this.T) != null && strArr.length > 0) {
            SearchActivity searchActivity = (SearchActivity) hVar;
            if (strArr.length == 0) {
                SearchResultFragment.a aVar = searchActivity.S.D0;
                if (aVar != null) {
                    aVar.obtainMessage(3).sendToTarget();
                }
                searchActivity.d0.setVisibility(0);
            } else {
                searchActivity.d0.setVisibility(8);
                SearchResultFragment searchResultFragment = searchActivity.S;
                if (searchResultFragment != null) {
                    searchResultFragment.V2(charSequence2, strArr, searchActivity.W);
                }
                searchActivity.W = 0;
            }
            this.T = null;
        } else if (this.q != null && (charSequence2.isEmpty() || !TextUtils.equals(charSequence2, this.A))) {
            ((SearchActivity) this.q).C0(charSequence2);
        }
        this.A = charSequence2;
        if (TextUtils.isEmpty(charSequence2)) {
            searchAutoComplete.setHint(this.w);
        }
    }

    public final void j(CharSequence charSequence, boolean z) {
        SearchAutoComplete searchAutoComplete = this.f15382a;
        if (!TextUtils.equals(searchAutoComplete.getText(), charSequence)) {
            searchAutoComplete.setText(charSequence);
        }
        if (charSequence != null) {
            searchAutoComplete.setSelection(searchAutoComplete.length());
            this.B = charSequence;
        }
        if (z && !TextUtils.isEmpty(charSequence)) {
            h();
        }
    }

    public final void k() {
        boolean z = true;
        int i2 = 0;
        if ((!(!TextUtils.isEmpty(this.f15382a.getText())) && !this.u && !f()) || !this.C) {
            z = false;
        }
        if (!z) {
            i2 = 8;
        }
        this.f.setVisibility(i2);
    }

    public final void l() {
        int[] iArr;
        if (this.f15382a.hasFocus()) {
            iArr = LinearLayout.FOCUSED_STATE_SET;
        } else {
            iArr = LinearLayout.EMPTY_STATE_SET;
        }
        Drawable background = this.c.getBackground();
        if (background != null) {
            background.setState(iArr);
        }
        Drawable background2 = this.d.getBackground();
        if (background2 != null) {
            background2.setState(iArr);
        }
        invalidate();
    }

    public final void m() {
        SpannableStringBuilder queryHint = getQueryHint();
        if (queryHint == null) {
            queryHint = "";
        }
        if (this.u) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("");
            spannableStringBuilder.append(queryHint);
            queryHint = spannableStringBuilder;
        }
        this.f15382a.setHint(queryHint);
    }

    public final void n() {
        boolean z;
        int i2 = 0;
        if (!this.z || this.v) {
            z = false;
        } else {
            z = true;
        }
        if (!z || !(this.e.getVisibility() == 0 || this.g.getVisibility() == 0)) {
            i2 = 8;
        }
        this.d.setVisibility(i2);
    }

    public final void o(boolean z) {
        int i2;
        this.v = z;
        boolean z2 = !TextUtils.isEmpty(this.f15382a.getText());
        ImageView imageView = this.e;
        int i3 = 8;
        imageView.setVisibility(8);
        if (z) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        this.b.setVisibility(i2);
        k();
        boolean z3 = !z2;
        if (this.z && !this.v && z3) {
            imageView.setVisibility(8);
            i3 = 0;
        }
        this.g.setVisibility(i3);
        n();
    }

    @Override // android.view.View, android.view.ViewGroup
    public final void onDetachedFromWindow() {
        removeCallbacks(this.U);
        super.onDetachedFromWindow();
    }

    @Override // android.view.KeyEvent.Callback, android.view.View
    public final boolean onKeyDown(int i2, KeyEvent keyEvent) {
        if (this.D == null) {
            return false;
        }
        return super.onKeyDown(i2, keyEvent);
    }

    @Override // android.widget.LinearLayout, android.view.View, android.view.ViewGroup
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        if (z) {
            SearchAutoComplete searchAutoComplete = this.f15382a;
            int[] iArr = this.o;
            searchAutoComplete.getLocationInWindow(iArr);
            int[] iArr2 = this.p;
            getLocationInWindow(iArr2);
            int i6 = iArr[1] - iArr2[1];
            int i7 = iArr[0] - iArr2[0];
            Rect rect = this.m;
            rect.set(i7, i6, searchAutoComplete.getWidth() + i7, searchAutoComplete.getHeight() + i6);
            int i8 = rect.left;
            int i9 = rect.right;
            int i10 = i5 - i3;
            Rect rect2 = this.n;
            rect2.set(i8, 0, i9, i10);
            l lVar = this.l;
            if (lVar == null) {
                l lVar2 = new l(rect2, rect, searchAutoComplete);
                this.l = lVar2;
                setTouchDelegate(lVar2);
                return;
            }
            lVar.b.set(rect2);
            Rect rect3 = lVar.d;
            rect3.set(rect2);
            int i11 = -lVar.e;
            rect3.inset(i11, i11);
            lVar.c.set(rect);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        int i4;
        if (this.v) {
            super.onMeasure(i2, i3);
            return;
        }
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (mode == Integer.MIN_VALUE) {
            int i5 = this.y;
            size = i5 > 0 ? Math.min(i5, size) : Math.min(getPreferredWidth(), size);
        } else if (mode == 0) {
            size = this.y;
            if (size <= 0) {
                size = getPreferredWidth();
            }
        } else if (mode == 1073741824 && (i4 = this.y) > 0) {
            size = Math.min(i4, size);
        }
        int mode2 = View.MeasureSpec.getMode(i3);
        int size2 = View.MeasureSpec.getSize(i3);
        if (mode2 == Integer.MIN_VALUE) {
            size2 = Math.min(getPreferredHeight(), size2);
        } else if (mode2 == 0) {
            size2 = getPreferredHeight();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        o(savedState.mIsIconified);
        requestLayout();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.mIsIconified = this.v;
        return savedState;
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        post(this.U);
    }

    @Override // android.view.View, android.view.ViewGroup
    public final boolean requestFocus(int i2, Rect rect) {
        if (this.x || !isFocusable()) {
            return false;
        }
        if (this.v) {
            return super.requestFocus(i2, rect);
        }
        boolean requestFocus = this.f15382a.requestFocus(i2, rect);
        if (requestFocus) {
            o(false);
        }
        return requestFocus;
    }

    public void setAppSearchData(Bundle bundle) {
        this.E = bundle;
    }

    public void setIconified(boolean z) {
        if (z) {
            g();
            return;
        }
        o(false);
        SearchAutoComplete searchAutoComplete = this.f15382a;
        searchAutoComplete.requestFocus();
        searchAutoComplete.setImeVisibility(true);
    }

    public void setIconifiedByDefault(boolean z) {
        if (this.u != z) {
            this.u = z;
            o(z);
            m();
        }
    }

    public void setImeOptions(int i2) {
        this.f15382a.setImeOptions(i2);
    }

    public void setImeVisibility(boolean z) {
        SearchAutoComplete searchAutoComplete = this.f15382a;
        if (searchAutoComplete != null) {
            searchAutoComplete.setImeVisibility(false);
        }
    }

    public void setInputType(int i2) {
        this.f15382a.setInputType(i2);
    }

    public void setMaxWidth(int i2) {
        this.y = i2;
        requestLayout();
    }

    public void setOnKeywordsSearchListener(h hVar) {
        this.r = hVar;
    }

    public void setOnQueryTextFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.s = onFocusChangeListener;
    }

    public void setOnQueryTextListener(i iVar) {
        this.q = iVar;
    }

    public void setOnWordDeleteListener(SearchActivity.a aVar) {
        this.t = aVar;
    }

    public void setQueryHint(@Nullable CharSequence charSequence) {
        this.w = charSequence;
        m();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:23:0x005f, code lost:
        if (getContext().getPackageManager().resolveActivity(r5, 65536) != null) goto L_0x0063;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void setSearchableInfo(android.app.SearchableInfo r5) {
        /*
            r4 = this;
            r4.D = r5
            com.oplus.gallery.searchpage.ui.SearchView$SearchAutoComplete r0 = r4.f15382a
            r1 = 1
            r2 = 65536(0x10000, float:9.1835E-41)
            if (r5 == 0) goto L_0x0030
            int r5 = r5.getImeOptions()
            r0.setImeOptions(r5)
            android.app.SearchableInfo r5 = r4.D
            int r5 = r5.getInputType()
            r3 = r5 & 15
            if (r3 != r1) goto L_0x002a
            r3 = -65537(0xfffffffffffeffff, float:NaN)
            r5 = r5 & r3
            android.app.SearchableInfo r3 = r4.D
            java.lang.String r3 = r3.getSuggestAuthority()
            if (r3 == 0) goto L_0x002a
            r5 = r5 | r2
            r3 = 524288(0x80000, float:7.34684E-40)
            r5 = r5 | r3
        L_0x002a:
            r0.setInputType(r5)
            r4.m()
        L_0x0030:
            android.app.SearchableInfo r5 = r4.D
            if (r5 == 0) goto L_0x0062
            boolean r5 = r5.getVoiceSearchEnabled()
            if (r5 == 0) goto L_0x0062
            android.app.SearchableInfo r5 = r4.D
            boolean r5 = r5.getVoiceSearchLaunchWebSearch()
            if (r5 == 0) goto L_0x0045
            android.content.Intent r5 = r4.i
            goto L_0x0051
        L_0x0045:
            android.app.SearchableInfo r5 = r4.D
            boolean r5 = r5.getVoiceSearchLaunchRecognizer()
            if (r5 == 0) goto L_0x0050
            android.content.Intent r5 = r4.j
            goto L_0x0051
        L_0x0050:
            r5 = 0
        L_0x0051:
            if (r5 == 0) goto L_0x0062
            android.content.Context r3 = r4.getContext()
            android.content.pm.PackageManager r3 = r3.getPackageManager()
            android.content.pm.ResolveInfo r5 = r3.resolveActivity(r5, r2)
            if (r5 == 0) goto L_0x0062
            goto L_0x0063
        L_0x0062:
            r1 = 0
        L_0x0063:
            r4.z = r1
            if (r1 == 0) goto L_0x006c
            java.lang.String r5 = "nm"
            r0.setPrivateImeOptions(r5)
        L_0x006c:
            boolean r5 = r4.v
            r4.o(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.searchpage.ui.SearchView.setSearchableInfo(android.app.SearchableInfo):void");
    }

    public SearchView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 16843904);
    }

    /* loaded from: classes10.dex */
    public static class SearchAutoComplete extends AppCompatAutoCompleteTextView {
        public SearchView b;
        public boolean c;
        public final a d = new a();

        /* renamed from: a */
        public int f15383a = getThreshold();

        /* loaded from: classes10.dex */
        public class a implements Runnable {
            public a() {
                SearchAutoComplete.this = r1;
            }

            @Override // java.lang.Runnable
            public final void run() {
                InputMethodManager inputMethodManager;
                SearchAutoComplete searchAutoComplete = SearchAutoComplete.this;
                if (searchAutoComplete.c && (inputMethodManager = (InputMethodManager) searchAutoComplete.getContext().getSystemService(InputMethodManager.class)) != null) {
                    inputMethodManager.showSoftInput(searchAutoComplete, 0);
                    searchAutoComplete.c = false;
                }
            }
        }

        public SearchAutoComplete(Context context) {
            super(context);
        }

        private int getSearchViewTextMinWidthDp() {
            Configuration configuration = getResources().getConfiguration();
            int d = ogj.d(getContext());
            int c = ogj.c(getContext());
            int i = configuration.orientation;
            if (d >= 960 && c >= 720 && i == 2) {
                return 256;
            }
            if (d >= 600) {
                return 192;
            }
            return 160;
        }

        public void setImeVisibility(boolean z) {
            InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService(InputMethodManager.class);
            if (inputMethodManager == null) {
                kg8.o("SearchView", "setImeVisibility--getSystemService is null", null);
                return;
            }
            a aVar = this.d;
            if (!z) {
                this.c = false;
                removeCallbacks(aVar);
                inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
            } else if (inputMethodManager.isActive(this)) {
                this.c = false;
                removeCallbacks(aVar);
                inputMethodManager.showSoftInput(this, 0);
            } else {
                this.c = true;
            }
        }

        @Override // android.widget.AutoCompleteTextView
        public final boolean enoughToFilter() {
            if (this.f15383a <= 0 || super.enoughToFilter()) {
                return true;
            }
            return false;
        }

        @Override // androidx.appcompat.widget.AppCompatAutoCompleteTextView, android.widget.TextView, android.view.View
        public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
            InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
            if (this.c) {
                a aVar = this.d;
                removeCallbacks(aVar);
                post(aVar);
            }
            return onCreateInputConnection;
        }

        @Override // android.view.View
        public final void onFinishInflate() {
            super.onFinishInflate();
            setMinWidth((int) TypedValue.applyDimension(1, (float) getSearchViewTextMinWidthDp(), getResources().getDisplayMetrics()));
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public final void onFocusChanged(boolean z, int i, Rect rect) {
            super.onFocusChanged(z, i, rect);
            SearchView searchView = this.b;
            searchView.o(searchView.v);
            searchView.post(searchView.U);
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public final boolean onKeyPreIme(int i, KeyEvent keyEvent) {
            if (i == 4) {
                if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                    KeyEvent.DispatcherState keyDispatcherState = getKeyDispatcherState();
                    if (keyDispatcherState != null) {
                        keyDispatcherState.startTracking(keyEvent, this);
                    }
                    return true;
                } else if (keyEvent.getAction() == 1) {
                    KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                    if (keyDispatcherState2 != null) {
                        keyDispatcherState2.handleUpEvent(keyEvent);
                    }
                    if (keyEvent.isTracking() && !keyEvent.isCanceled()) {
                        this.b.clearFocus();
                        setImeVisibility(false);
                        return true;
                    }
                }
            }
            return super.onKeyPreIme(i, keyEvent);
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public final void onWindowFocusChanged(boolean z) {
            super.onWindowFocusChanged(z);
            if (z && this.b.hasFocus() && getVisibility() == 0) {
                this.c = true;
                Context context = getContext();
                int i = SearchView.W;
                int i2 = context.getResources().getConfiguration().orientation;
            }
        }

        public void setSearchView(SearchView searchView) {
            this.b = searchView;
        }

        @Override // android.widget.AutoCompleteTextView
        public void setThreshold(int i) {
            super.setThreshold(i);
            this.f15383a = i;
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet, int i) {
            super(context, attributeSet, i);
        }

        @Override // android.widget.AutoCompleteTextView
        public final void performCompletion() {
        }

        @Override // android.widget.AutoCompleteTextView
        public final void replaceText(CharSequence charSequence) {
        }
    }

    public SearchView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2, 0);
        this.k = new ArrayMap();
        this.m = new Rect();
        this.n = new Rect();
        this.o = new int[2];
        this.p = new int[2];
        this.A = "";
        this.C = false;
        this.S = true;
        this.U = new a();
        b bVar = new b();
        c cVar = new c();
        d dVar = new d();
        e eVar = new e();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.SearchView, i2, 0);
        ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(R$layout.search_view, (ViewGroup) this, true);
        SearchAutoComplete searchAutoComplete = (SearchAutoComplete) findViewById(R$id.search_src_text);
        this.f15382a = searchAutoComplete;
        searchAutoComplete.setSearchView(this);
        this.b = findViewById(R$id.search_edit_frame);
        this.c = findViewById(R$id.search_plate);
        this.d = findViewById(R$id.submit_area);
        this.e = (ImageView) findViewById(R$id.search_go_btn);
        ImageView imageView = (ImageView) findViewById(R$id.search_close_btn);
        this.f = imageView;
        this.g = (ImageView) findViewById(R$id.search_voice_btn);
        this.h = (LinearLayout) findViewById(R$id.search_word_layout);
        imageView.setOnClickListener(bVar);
        searchAutoComplete.setOnClickListener(bVar);
        searchAutoComplete.addTextChangedListener(dVar);
        searchAutoComplete.setOnEditorActionListener(cVar);
        searchAutoComplete.setOnKeyListener(eVar);
        searchAutoComplete.setOnFocusChangeListener(new gnj(this));
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(R.styleable.SearchView_android_maxWidth, -1);
        if (dimensionPixelSize != -1) {
            setMaxWidth(dimensionPixelSize);
        }
        int i3 = obtainStyledAttributes.getInt(R.styleable.SearchView_android_imeOptions, -1);
        if (i3 != -1) {
            setImeOptions(i3);
        }
        int i4 = obtainStyledAttributes.getInt(R.styleable.SearchView_android_inputType, -1);
        if (i4 != -1) {
            setInputType(i4);
        }
        if (getFocusable() == 16) {
            setFocusable(1);
        }
        obtainStyledAttributes.recycle();
        this.w = getResources().getText(R$string.model_search_hint);
        this.G = getResources().getDimensionPixelSize(R$dimen.android_search_auto_recommend_text_padding_start);
        this.F = getResources().getDimension(R$dimen.android_search_auto_recommend_text_size);
        this.H = getResources().getDimensionPixelSize(R$dimen.android_search_auto_recommend_text_padding_top);
        this.O = getResources().getDimensionPixelSize(R$dimen.android_search_auto_recommend_text_padding_to_clear_button);
        getResources().getDimension(R$dimen.search_record_group_text_size);
        this.P = getResources().getDimensionPixelSize(R$dimen.search_view_word_mrgin_right);
        this.Q = context.getResources().getDimensionPixelSize(R$dimen.gl_search_item_text_width_max);
        this.R = context.getResources().getDimensionPixelSize(R$dimen.gl_search_item_text_height_max);
        Intent intent = new Intent("android.speech.action.WEB_SEARCH");
        this.i = intent;
        intent.addFlags(268435456);
        intent.putExtra("android.speech.extra.LANGUAGE_MODEL", "web_search");
        Intent intent2 = new Intent("android.speech.action.RECOGNIZE_SPEECH");
        this.j = intent2;
        intent2.addFlags(268435456);
        o(this.u);
        m();
        setIconified(false);
    }

    public void setOnCloseListener(g gVar) {
    }

    public void setOnSearchViewClickListener(j jVar) {
    }

    public void setOnSuggestionListener(k kVar) {
    }

    /* loaded from: classes10.dex */
    public class d implements TextWatcher {
        public d() {
            SearchView.this = r1;
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
            SearchView.this.S = true;
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            kg8.e("SearchView", "onTextChanged() called with: s = [" + ((Object) charSequence) + "], start = [" + i + "], before = [" + i2 + "], after = [" + i3 + "]", null);
            SearchView searchView = SearchView.this;
            if (searchView.S) {
                searchView.i(searchView.e(charSequence));
            }
            searchView.k();
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }
}
