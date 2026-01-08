package com.coui.appcompat.statement;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.baidu.platform.comapi.map.MapController;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.button.COUIButtonLayout;
import com.coui.appcompat.button.SimpleButtonGroupCtrl;
import com.coui.appcompat.button.SingleButtonWrap;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.coui.appcompat.dialog.widget.COUIMaxHeightNestedScrollView;
import com.coui.appcompat.grid.COUIResponsiveUtils;
import com.coui.appcompat.panel.COUIBottomSheetDialog;
import com.coui.appcompat.panel.COUIPanelBarView;
import com.coui.appcompat.panel.COUIPanelMultiWindowUtils;
import com.coui.appcompat.statement.COUIStatementPanelStateChangeListener;
import com.coui.appcompat.statement.COUIUserStatementDialog;
import com.coui.appcompat.textutil.COUIChangeTextUtil;
import com.coui.appcompat.textviewcompatutil.COUITextViewCompatUtil;
import com.coui.component.responsiveui.unit.Dp;
import com.oplus.aiunit.vision.em2;
import com.oplus.aiunit.vision.fm2;
import com.oplus.aiunit.vision.gm2;
import com.oplus.aiunit.vision.im2;
import com.oplus.aiunit.vision.jm2;
import com.oplus.aiunit.vision.km2;
import com.oplus.aiunit.vision.lm2;
import com.oplus.aiunit.vision.mm2;
import com.oplus.aiunit.vision.nm2;
import com.oplus.aiunit.vision.om2;
import com.oplus.aiunit.vision.pm2;
import com.oplus.aiunit.vision.q15;
import com.oplus.aiunit.vision.vk2;
import com.support.appcompat.R$attr;
import com.support.panel.R$style;
import com.support.statement.R$dimen;
import com.support.statement.R$id;
import com.support.statement.R$layout;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: COUIUserStatementDialog.kt */
@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001a\b\u0016\u0018\u0000 \u00012\u00020\u0001:\u0014\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001B-\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0002\u0010\tJ$\u0010k\u001a\u00020l2\b\u0010a\u001a\u0004\u0018\u00010\u000b2\b\u0010Y\u001a\u0004\u0018\u00010\u000b2\u0006\u0010m\u001a\u00020nH\u0002J\u0018\u0010o\u001a\u00020l2\u0006\u0010p\u001a\u00020F2\u0006\u0010q\u001a\u00020rH\u0002J\u0010\u0010s\u001a\u00020l2\u0006\u0010q\u001a\u00020rH\u0002J\b\u0010t\u001a\u00020\u0005H\u0002J\b\u0010u\u001a\u00020\u0005H\u0002J$\u0010v\u001a\u0002022\b\u0010a\u001a\u0004\u0018\u00010\u000b2\b\u0010Y\u001a\u0004\u0018\u00010\u000b2\u0006\u0010m\u001a\u00020nH\u0002J\u0010\u0010w\u001a\u00020l2\u0006\u0010x\u001a\u00020JH\u0002J\b\u0010y\u001a\u00020lH\u0002J\b\u0010z\u001a\u00020lH\u0002J\u0010\u0010{\u001a\u00020l2\u0006\u0010x\u001a\u00020gH\u0002J\u0010\u0010|\u001a\u00020l2\u0006\u0010m\u001a\u00020nH\u0002J\u000e\u0010\u0015\u001a\u00020l2\u0006\u0010}\u001a\u00020\u0005J\u000e\u0010&\u001a\u00020l2\u0006\u0010}\u001a\u00020\u0005J\u0010\u0010~\u001a\u00020l2\u0006\u0010\u001a\u00020*H\u0017J\u000e\u0010[\u001a\u00020l2\u0006\u0010}\u001a\u00020\u0005J\u000e\u0010c\u001a\u00020l2\u0006\u0010}\u001a\u00020\u0005J\u000e\u0010j\u001a\u00020l2\u0006\u0010}\u001a\u00020\u0005J\t\u0010\u0001\u001a\u00020lH\u0016J\u0011\u0010\u0001\u001a\u00020l2\u0006\u0010q\u001a\u00020rH\u0016R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u000bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u000fR\u000e\u0010\u0016\u001a\u00020\u0017X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001c\u0010!\u001a\u0004\u0018\u00010\u001cX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u001e\"\u0004\b#\u0010 R\u001c\u0010$\u001a\u0004\u0018\u00010\u000bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\r\"\u0004\b&\u0010\u000fR\u000e\u0010'\u001a\u00020\u0005X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0005X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020*X\u000e¢\u0006\u0002\n\u0000R\u001c\u0010+\u001a\u0004\u0018\u00010,X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u0010\u00101\u001a\u0004\u0018\u000102X\u000e¢\u0006\u0002\n\u0000R\u0010\u00103\u001a\u0004\u0018\u000102X\u000e¢\u0006\u0002\n\u0000R4\u00107\u001a\n\u0012\u0004\u0012\u000206\u0018\u0001052\u000e\u00104\u001a\n\u0012\u0004\u0012\u000206\u0018\u000105@FX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u0018\u0010<\u001a\f\u0012\b\u0012\u00060>R\u00020\u00000=X\u000e¢\u0006\u0002\n\u0000R\u001c\u0010?\u001a\u0004\u0018\u00010@X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\u000e\u0010E\u001a\u00020FX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020\u0005X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010H\u001a\u0004\u0018\u00010\u001cX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010I\u001a\u0004\u0018\u00010JX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010K\u001a\u0004\u0018\u00010\u001cX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010L\u001a\u0004\u0018\u00010MX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010N\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010O\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u001c\u0010P\u001a\u0004\u0018\u00010QX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR\u000e\u0010V\u001a\u00020\u0005X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010W\u001a\u00020\u0005X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010X\u001a\u00020\u0005X\u0004¢\u0006\u0002\n\u0000R\u001c\u0010Y\u001a\u0004\u0018\u00010\u000bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bZ\u0010\r\"\u0004\b[\u0010\u000fR\u000e\u0010\\\u001a\u00020\u0005X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010]\u001a\u00020\u0005X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010^\u001a\u0004\u0018\u00010\u001cX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010_\u001a\u0004\u0018\u00010`X\u000e¢\u0006\u0002\n\u0000R\u001c\u0010a\u001a\u0004\u0018\u00010\u000bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bb\u0010\r\"\u0004\bc\u0010\u000fR\u000e\u0010d\u001a\u00020\u0005X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010e\u001a\u0004\u0018\u00010\u001cX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010f\u001a\u0004\u0018\u00010gX\u000e¢\u0006\u0002\n\u0000R\u001c\u0010h\u001a\u0004\u0018\u00010\u000bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bi\u0010\r\"\u0004\bj\u0010\u000f¨\u0006\u0001"}, d2 = {"Lcom/coui/appcompat/statement/COUIUserStatementDialog;", "Lcom/coui/appcompat/panel/COUIBottomSheetDialog;", "context", "Landroid/content/Context;", "theme", "", "frequency", "", "dampingRatio", "(Landroid/content/Context;IFF)V", "appMessage", "", "getAppMessage", "()Ljava/lang/CharSequence;", "setAppMessage", "(Ljava/lang/CharSequence;)V", "appName", "getAppName", "setAppName", "bottomButtonText", "getBottomButtonText", "setBottomButtonText", "changeEnumUIListener", "Lcom/coui/appcompat/statement/COUIStatementPanelStateChangeListener;", "contentPaddingEnd", "customLayoutMinHeight", "customPaddingTop", "customView", "Landroid/view/View;", "getCustomView", "()Landroid/view/View;", "setCustomView", "(Landroid/view/View;)V", "customViewTiny", "getCustomViewTiny", "setCustomViewTiny", "exitButtonText", "getExitButtonText", "setExitButtonText", "expandPanelMarginTop", "expandScrollPadding", "isFullPage", "", "itemClickListener", "Lcom/coui/appcompat/statement/COUIUserStatementDialog$OnItemClickListener;", "getItemClickListener", "()Lcom/coui/appcompat/statement/COUIUserStatementDialog$OnItemClickListener;", "setItemClickListener", "(Lcom/coui/appcompat/statement/COUIUserStatementDialog$OnItemClickListener;)V", "layoutChangeListenerFromNormal", "Landroid/view/View$OnLayoutChangeListener;", "layoutChangeListenerFromSmallLand", "value", "", "Lcom/coui/appcompat/statement/COUIUserStatementDialog$COUIUserStatementListItem;", "listItems", "getListItems", "()Ljava/util/List;", "setListItems", "(Ljava/util/List;)V", "listViewHolderArray", "", "Lcom/coui/appcompat/statement/COUIUserStatementDialog$ListItemViewHolder;", "logoDrawable", "Landroid/graphics/drawable/Drawable;", "getLogoDrawable", "()Landroid/graphics/drawable/Drawable;", "setLogoDrawable", "(Landroid/graphics/drawable/Drawable;)V", "mEnumPanelStatusType", "Lcom/coui/appcompat/statement/COUIStatementPanelStateChangeListener$PanelStatusTypeEnum;", "messagePaddingTop", "miniContentView", "miniContentViewHolder", "Lcom/coui/appcompat/statement/COUIUserStatementDialog$MINIContentViewHolder;", "normalContentView", "normalContentViewHolder", "Lcom/coui/appcompat/statement/COUIUserStatementDialog$NormalContentViewHolder;", "oldScreenHeightDp", "oldScreenWidthDp", "onButtonClickListener", "Lcom/coui/appcompat/statement/COUIUserStatementDialog$OnButtonClickListener;", "getOnButtonClickListener", "()Lcom/coui/appcompat/statement/COUIUserStatementDialog$OnButtonClickListener;", "setOnButtonClickListener", "(Lcom/coui/appcompat/statement/COUIUserStatementDialog$OnButtonClickListener;)V", "panelEndPadding", "panelPaddingTopMin", "panelStartPadding", "protocolText", "getProtocolText", "setProtocolText", "scrollTextMaxHeight", "scrollTextMaxHeightNormal", "smallLandContentView", "smallLandContentViewHolder", "Lcom/coui/appcompat/statement/COUIUserStatementDialog$SmallLandContentViewHolder;", "statement", "getStatement", "setStatement", "subTitlePaddingTop", "tinyContentView", "tinyContentViewHolder", "Lcom/coui/appcompat/statement/COUIUserStatementDialog$TinyContentViewHolder;", "titleText", "getTitleText", "setTitleText", "addOnLayoutChangeListenerToScrollText", "", "viewHolder", "Lcom/coui/appcompat/statement/COUIUserStatementDialog$ContentViewHolder;", "changePanelState", "enumType", "configuration", "Landroid/content/res/Configuration;", "checkPanelStatus", "getPanelHeight", "getPanelWidth", "initLayoutChangeListener", "initMINIView", "contentViewHolder", "initNormalView", "initSmallLandView", "initTinyView", "initViewHolderBind", "id", "setIsShowInMaxHeight", "isShowInMaxHeight", "show", "updateLayoutWhileConfigChange", "COUIUserStatementListItem", "Companion", "ContentViewHolder", "ListItemViewHolder", "MINIContentViewHolder", "NormalContentViewHolder", "OnButtonClickListener", "OnItemClickListener", "SmallLandContentViewHolder", "TinyContentViewHolder", "coui-support-statement_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes5.dex */
public class COUIUserStatementDialog extends COUIBottomSheetDialog {
    public static final float BUTTON_EXTSIZE;
    public static final Companion Companion = new Companion(null);
    public static final float SCROLL_TEXTSIZE;
    public static final float TITLE_TEXTSIZE;
    private CharSequence appMessage;
    private CharSequence appName;
    private CharSequence bottomButtonText;
    private COUIStatementPanelStateChangeListener changeEnumUIListener;
    private final int contentPaddingEnd;
    private final int customLayoutMinHeight;
    private final int customPaddingTop;
    private View customView;
    private View customViewTiny;
    private CharSequence exitButtonText;
    private final int expandPanelMarginTop;
    private final int expandScrollPadding;
    private boolean isFullPage;
    private OnItemClickListener itemClickListener;
    private View.OnLayoutChangeListener layoutChangeListenerFromNormal;
    private View.OnLayoutChangeListener layoutChangeListenerFromSmallLand;
    private List<COUIUserStatementListItem> listItems;
    private List<ListItemViewHolder> listViewHolderArray;
    private Drawable logoDrawable;
    private COUIStatementPanelStateChangeListener.PanelStatusTypeEnum mEnumPanelStatusType;
    private final int messagePaddingTop;
    private View miniContentView;
    private MINIContentViewHolder miniContentViewHolder;
    private View normalContentView;
    private NormalContentViewHolder normalContentViewHolder;
    private int oldScreenHeightDp;
    private int oldScreenWidthDp;
    private OnButtonClickListener onButtonClickListener;
    private final int panelEndPadding;
    private final int panelPaddingTopMin;
    private final int panelStartPadding;
    private CharSequence protocolText;
    private final int scrollTextMaxHeight;
    private final int scrollTextMaxHeightNormal;
    private View smallLandContentView;
    private SmallLandContentViewHolder smallLandContentViewHolder;
    private CharSequence statement;
    private final int subTitlePaddingTop;
    private View tinyContentView;
    private TinyContentViewHolder tinyContentViewHolder;
    private CharSequence titleText;

    /* compiled from: COUIUserStatementDialog.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J-\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0005HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/coui/appcompat/statement/COUIUserStatementDialog$COUIUserStatementListItem;", "", "icon", "Landroid/graphics/drawable/Drawable;", "title", "", "message", "(Landroid/graphics/drawable/Drawable;Ljava/lang/String;Ljava/lang/String;)V", "getIcon", "()Landroid/graphics/drawable/Drawable;", "setIcon", "(Landroid/graphics/drawable/Drawable;)V", "getMessage", "()Ljava/lang/String;", "setMessage", "(Ljava/lang/String;)V", "getTitle", "setTitle", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "coui-support-statement_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class COUIUserStatementListItem {
        private Drawable icon;
        private String message;
        private String title;

        public COUIUserStatementListItem(Drawable drawable, String str, String str2) {
            this.icon = drawable;
            this.title = str;
            this.message = str2;
        }

        public static /* synthetic */ COUIUserStatementListItem copy$default(COUIUserStatementListItem cOUIUserStatementListItem, Drawable drawable, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                drawable = cOUIUserStatementListItem.icon;
            }
            if ((i & 2) != 0) {
                str = cOUIUserStatementListItem.title;
            }
            if ((i & 4) != 0) {
                str2 = cOUIUserStatementListItem.message;
            }
            return cOUIUserStatementListItem.copy(drawable, str, str2);
        }

        public final Drawable component1() {
            return this.icon;
        }

        public final String component2() {
            return this.title;
        }

        public final String component3() {
            return this.message;
        }

        public final COUIUserStatementListItem copy(Drawable drawable, String str, String str2) {
            return new COUIUserStatementListItem(drawable, str, str2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof COUIUserStatementListItem)) {
                return false;
            }
            COUIUserStatementListItem cOUIUserStatementListItem = (COUIUserStatementListItem) obj;
            if (Intrinsics.areEqual(this.icon, cOUIUserStatementListItem.icon) && Intrinsics.areEqual(this.title, cOUIUserStatementListItem.title) && Intrinsics.areEqual(this.message, cOUIUserStatementListItem.message)) {
                return true;
            }
            return false;
        }

        public final Drawable getIcon() {
            return this.icon;
        }

        public final String getMessage() {
            return this.message;
        }

        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            int i;
            int i2;
            Drawable drawable = this.icon;
            int i3 = 0;
            if (drawable == null) {
                i = 0;
            } else {
                i = drawable.hashCode();
            }
            int i4 = i * 31;
            String str = this.title;
            if (str == null) {
                i2 = 0;
            } else {
                i2 = str.hashCode();
            }
            int i5 = (i4 + i2) * 31;
            String str2 = this.message;
            if (str2 != null) {
                i3 = str2.hashCode();
            }
            return i5 + i3;
        }

        public final void setIcon(Drawable drawable) {
            this.icon = drawable;
        }

        public final void setMessage(String str) {
            this.message = str;
        }

        public final void setTitle(String str) {
            this.title = str;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("COUIUserStatementListItem(icon=");
            sb.append(this.icon);
            sb.append(", title=");
            sb.append(this.title);
            sb.append(", message=");
            return q15.a(sb, this.message, ')');
        }
    }

    /* compiled from: COUIUserStatementDialog.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/coui/appcompat/statement/COUIUserStatementDialog$Companion;", "", "()V", "BUTTON_EXTSIZE", "", "SCROLL_TEXTSIZE", "TITLE_TEXTSIZE", "coui-support-statement_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* compiled from: COUIUserStatementDialog.kt */
    @Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010m\u001a\u00020nJ\u0010\u0010o\u001a\u00020n2\b\u0010p\u001a\u0004\u0018\u00010\u0003J\u001a\u0010q\u001a\u00020n2\u0012\u0010r\u001a\u000e\u0012\b\u0012\u00060tR\u00020u\u0018\u00010sJ\b\u0010v\u001a\u00020nH\u0016J\u0018\u0010w\u001a\u00020n2\u0006\u0010x\u001a\u00020y2\u0006\u0010\u0002\u001a\u00020\u0003H\u0016J\u0018\u0010z\u001a\u00020n2\u0006\u0010x\u001a\u00020y2\u0006\u0010\u0002\u001a\u00020\u0003H\u0016J<\u0010{\u001a\u00020n2\u000e\u0010|\u001a\n\u0012\u0004\u0012\u00020~\u0018\u00010}2\b\u0010p\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u001a\u00020\b2\u0007\u0010\u0001\u001a\u00020\b2\u0007\u0010\u0001\u001a\u00020\bH\u0016R\u0014\u0010\u0007\u001a\u00020\bXD¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001d\u001a\u00020\u001eX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001a\u0010#\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001a\u0010(\u001a\u00020)X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001c\u0010.\u001a\u0004\u0018\u00010)X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010+\"\u0004\b0\u0010-R\u001a\u00101\u001a\u000202X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u001a\u00107\u001a\u000202X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00104\"\u0004\b9\u00106R\u001c\u0010:\u001a\u0004\u0018\u00010;X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u001a\u0010@\u001a\u00020;X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010=\"\u0004\bB\u0010?R\u001a\u0010C\u001a\u00020;X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010=\"\u0004\bE\u0010?R\u001c\u0010F\u001a\u0004\u0018\u00010GX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\u001c\u0010L\u001a\u0004\u0018\u00010MX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\u001a\u0010R\u001a\u00020SX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR\u001a\u0010X\u001a\u00020\u0012X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bY\u0010\u0014\"\u0004\bZ\u0010\u0016R\u001a\u0010[\u001a\u00020\u0012X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\\\u0010\u0014\"\u0004\b]\u0010\u0016R\u001a\u0010^\u001a\u00020\u0018X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b_\u0010\u001a\"\u0004\b`\u0010\u001cR\u001a\u0010a\u001a\u00020\u0018X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bb\u0010\u001a\"\u0004\bc\u0010\u001cR\u001a\u0010d\u001a\u00020\u0018X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\be\u0010\u001a\"\u0004\bf\u0010\u001cR\u001a\u0010g\u001a\u00020\u0018X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bh\u0010\u001a\"\u0004\bi\u0010\u001cR\u001a\u0010j\u001a\u00020\u0018X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bk\u0010\u001a\"\u0004\bl\u0010\u001c¨\u0006\u0001"}, d2 = {"Lcom/coui/appcompat/statement/COUIUserStatementDialog$ContentViewHolder;", "", "view", "Landroid/view/View;", "context", "Landroid/content/Context;", "(Landroid/view/View;Landroid/content/Context;)V", "BTN_MAX_LINE", "", "getBTN_MAX_LINE", "()I", "bottomButtonWrap", "Lcom/coui/appcompat/button/SingleButtonWrap;", "getBottomButtonWrap", "()Lcom/coui/appcompat/button/SingleButtonWrap;", "setBottomButtonWrap", "(Lcom/coui/appcompat/button/SingleButtonWrap;)V", "btnConfirm", "Lcom/coui/appcompat/button/COUIButton;", "getBtnConfirm", "()Lcom/coui/appcompat/button/COUIButton;", "setBtnConfirm", "(Lcom/coui/appcompat/button/COUIButton;)V", "exitButton", "Landroid/widget/TextView;", "getExitButton", "()Landroid/widget/TextView;", "setExitButton", "(Landroid/widget/TextView;)V", "ivLogo", "Landroid/widget/ImageView;", "getIvLogo", "()Landroid/widget/ImageView;", "setIvLogo", "(Landroid/widget/ImageView;)V", "llContentStatementContentChild", "getLlContentStatementContentChild", "()Landroid/view/View;", "setLlContentStatementContentChild", "(Landroid/view/View;)V", "llListLayout", "Landroid/widget/LinearLayout;", "getLlListLayout", "()Landroid/widget/LinearLayout;", "setLlListLayout", "(Landroid/widget/LinearLayout;)V", "llStatementContentLayout", "getLlStatementContentLayout", "setLlStatementContentLayout", "rlCustomLayout", "Landroid/widget/RelativeLayout;", "getRlCustomLayout", "()Landroid/widget/RelativeLayout;", "setRlCustomLayout", "(Landroid/widget/RelativeLayout;)V", "rlCustomParentLayout", "getRlCustomParentLayout", "setRlCustomParentLayout", "scrollCustomLayout", "Lcom/coui/appcompat/statement/COUIComponentMaxHeightScrollView;", "getScrollCustomLayout", "()Lcom/coui/appcompat/statement/COUIComponentMaxHeightScrollView;", "setScrollCustomLayout", "(Lcom/coui/appcompat/statement/COUIComponentMaxHeightScrollView;)V", "scrollText", "getScrollText", "setScrollText", "scrollTextStatementProtocol", "getScrollTextStatementProtocol", "setScrollTextStatementProtocol", "simpleButtonGroupCtrl", "Lcom/coui/appcompat/button/SimpleButtonGroupCtrl;", "getSimpleButtonGroupCtrl", "()Lcom/coui/appcompat/button/SimpleButtonGroupCtrl;", "setSimpleButtonGroupCtrl", "(Lcom/coui/appcompat/button/SimpleButtonGroupCtrl;)V", "slStatementContentLayout", "Lcom/coui/appcompat/dialog/widget/COUIMaxHeightNestedScrollView;", "getSlStatementContentLayout", "()Lcom/coui/appcompat/dialog/widget/COUIMaxHeightNestedScrollView;", "setSlStatementContentLayout", "(Lcom/coui/appcompat/dialog/widget/COUIMaxHeightNestedScrollView;)V", "smallLandButtonLayout", "Lcom/coui/appcompat/button/COUIButtonLayout;", "getSmallLandButtonLayout", "()Lcom/coui/appcompat/button/COUIButtonLayout;", "setSmallLandButtonLayout", "(Lcom/coui/appcompat/button/COUIButtonLayout;)V", "smallLandConfirmButton", "getSmallLandConfirmButton", "setSmallLandConfirmButton", "smallLandExitButton", "getSmallLandExitButton", "setSmallLandExitButton", "tvLogoMessage", "getTvLogoMessage", "setTvLogoMessage", "tvLogoName", "getTvLogoName", "setTvLogoName", "tvLogoSubTitle", "getTvLogoSubTitle", "setTvLogoSubTitle", "tvStatementProtocol", "getTvStatementProtocol", "setTvStatementProtocol", "txtStatement", "getTxtStatement", "setTxtStatement", "bindBottomButtonWarp", "", "bindCustomView", "customView", "bindList", "listItems", "", "Lcom/coui/appcompat/statement/COUIUserStatementDialog$ListItemViewHolder;", "Lcom/coui/appcompat/statement/COUIUserStatementDialog;", "bindSimpleButtonGroupCtrl", "refreshBottomButtonWarp", "configuration", "Landroid/content/res/Configuration;", "refreshSimpleButtonGroupCtrl", "updateLayoutUiVisibleState", "list", "", "Lcom/coui/appcompat/statement/COUIUserStatementDialog$COUIUserStatementListItem;", "messagePaddingTop", "customPaddingTop", "subTitlePaddingTop", "coui-support-statement_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static class ContentViewHolder {
        private final int BTN_MAX_LINE = 2;
        private SingleButtonWrap bottomButtonWrap;
        private COUIButton btnConfirm;
        private TextView exitButton;
        private ImageView ivLogo;
        private View llContentStatementContentChild;
        private LinearLayout llListLayout;
        private LinearLayout llStatementContentLayout;
        private RelativeLayout rlCustomLayout;
        private RelativeLayout rlCustomParentLayout;
        private COUIComponentMaxHeightScrollView scrollCustomLayout;
        private COUIComponentMaxHeightScrollView scrollText;
        private COUIComponentMaxHeightScrollView scrollTextStatementProtocol;
        private SimpleButtonGroupCtrl simpleButtonGroupCtrl;
        private COUIMaxHeightNestedScrollView slStatementContentLayout;
        private COUIButtonLayout smallLandButtonLayout;
        private COUIButton smallLandConfirmButton;
        private COUIButton smallLandExitButton;
        private TextView tvLogoMessage;
        private TextView tvLogoName;
        private TextView tvLogoSubTitle;
        private TextView tvStatementProtocol;
        private TextView txtStatement;

        public ContentViewHolder(View view, Context context) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(context, "context");
            this.llStatementContentLayout = (LinearLayout) view.findViewById(R$id.ll_statement_content_layout);
            this.slStatementContentLayout = (COUIMaxHeightNestedScrollView) view.findViewById(R$id.sl_statement_content_layout);
            View inflate = LayoutInflater.from(context).inflate(R$layout.coui_component_statement_content_item, (ViewGroup) null);
            Intrinsics.checkNotNullExpressionValue(inflate, "from(context)\n          …ement_content_item, null)");
            this.llContentStatementContentChild = inflate;
            LinearLayout linearLayout = this.llStatementContentLayout;
            if (linearLayout != null) {
                linearLayout.addView(inflate);
            }
            if (inflate.getLayoutParams() != null) {
                ViewGroup.LayoutParams layoutParams = inflate.getLayoutParams();
                Intrinsics.checkNotNullExpressionValue(layoutParams, "layoutParams");
                layoutParams.width = -1;
                layoutParams.height = -1;
                inflate.setLayoutParams(layoutParams);
            }
            this.btnConfirm = (COUIButton) view.findViewById(R$id.btn_confirm);
            TextView textView = (TextView) view.findViewById(R$id.txt_exit);
            this.exitButton = textView;
            if (textView != null) {
                textView.setTextSize(2, 16.0f);
                COUIChangeTextUtil.adaptFontSize(textView, 4);
            }
            View findViewById = view.findViewById(R$id.small_land_button_layout);
            Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(R.id.small_land_button_layout)");
            COUIButtonLayout cOUIButtonLayout = (COUIButtonLayout) findViewById;
            this.smallLandButtonLayout = cOUIButtonLayout;
            cOUIButtonLayout.setLimitHeight(true);
            this.smallLandButtonLayout.setForceSmallScreenWidth(true);
            View findViewById2 = view.findViewById(R$id.small_land_btn_confirm);
            Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(R.id.small_land_btn_confirm)");
            this.smallLandConfirmButton = (COUIButton) findViewById2;
            View findViewById3 = view.findViewById(R$id.small_land_btn_exit);
            Intrinsics.checkNotNullExpressionValue(findViewById3, "findViewById(R.id.small_land_btn_exit)");
            this.smallLandExitButton = (COUIButton) findViewById3;
            View findViewById4 = view.findViewById(R$id.iv_logo);
            Intrinsics.checkNotNullExpressionValue(findViewById4, "findViewById(R.id.iv_logo)");
            this.ivLogo = (ImageView) findViewById4;
            View findViewById5 = view.findViewById(R$id.tv_logo_sub_title);
            Intrinsics.checkNotNullExpressionValue(findViewById5, "findViewById(R.id.tv_logo_sub_title)");
            this.tvLogoSubTitle = (TextView) findViewById5;
            View findViewById6 = view.findViewById(R$id.tv_logo_name);
            Intrinsics.checkNotNullExpressionValue(findViewById6, "findViewById(R.id.tv_logo_name)");
            this.tvLogoName = (TextView) findViewById6;
            this.scrollCustomLayout = (COUIComponentMaxHeightScrollView) view.findViewById(R$id.scroll_custom_layout);
            View findViewById7 = view.findViewById(R$id.rl_custom_layout);
            Intrinsics.checkNotNullExpressionValue(findViewById7, "findViewById(R.id.rl_custom_layout)");
            this.rlCustomLayout = (RelativeLayout) findViewById7;
            View findViewById8 = view.findViewById(R$id.tv_logo_message);
            Intrinsics.checkNotNullExpressionValue(findViewById8, "findViewById(R.id.tv_logo_message)");
            this.tvLogoMessage = (TextView) findViewById8;
            View findViewById9 = view.findViewById(R$id.ll_list_layout);
            Intrinsics.checkNotNullExpressionValue(findViewById9, "findViewById(R.id.ll_list_layout)");
            this.llListLayout = (LinearLayout) findViewById9;
            View findViewById10 = view.findViewById(R$id.scroll_text);
            Intrinsics.checkNotNullExpressionValue(findViewById10, "findViewById(R.id.scroll_text)");
            this.scrollText = (COUIComponentMaxHeightScrollView) findViewById10;
            View findViewById11 = view.findViewById(R$id.txt_statement);
            Intrinsics.checkNotNullExpressionValue(findViewById11, "findViewById(R.id.txt_statement)");
            this.txtStatement = (TextView) findViewById11;
            View findViewById12 = view.findViewById(R$id.scroll_text_statement_protocol);
            Intrinsics.checkNotNullExpressionValue(findViewById12, "findViewById(R.id.scroll_text_statement_protocol)");
            this.scrollTextStatementProtocol = (COUIComponentMaxHeightScrollView) findViewById12;
            View findViewById13 = view.findViewById(R$id.statement_protocol);
            Intrinsics.checkNotNullExpressionValue(findViewById13, "findViewById(R.id.statement_protocol)");
            this.tvStatementProtocol = (TextView) findViewById13;
            View findViewById14 = view.findViewById(R$id.rl_custom_parent_layout);
            Intrinsics.checkNotNullExpressionValue(findViewById14, "findViewById(R.id.rl_custom_parent_layout)");
            this.rlCustomParentLayout = (RelativeLayout) findViewById14;
        }

        public final void bindBottomButtonWarp() {
            SingleButtonWrap singleButtonWrap;
            COUIButton cOUIButton = this.btnConfirm;
            if (cOUIButton != null) {
                singleButtonWrap = new SingleButtonWrap(cOUIButton, 0);
            } else {
                singleButtonWrap = null;
            }
            this.bottomButtonWrap = singleButtonWrap;
        }

        public final void bindCustomView(View view) {
            if (this.rlCustomLayout.getChildCount() != 0) {
                this.rlCustomLayout.removeAllViews();
            }
            if (view != null) {
                if (view.getParent() != null) {
                    ViewParent parent = view.getParent();
                    Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                    ((ViewGroup) parent).removeAllViews();
                }
                this.rlCustomLayout.addView(view);
            }
        }

        public final void bindList(List<ListItemViewHolder> list) {
            LinearLayout linearLayout = this.llListLayout;
            if (linearLayout.getChildCount() != 0) {
                linearLayout.removeAllViews();
            }
            if (list != null) {
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    ListItemViewHolder listItemViewHolder = list.get(i);
                    if (listItemViewHolder.getMItemView().getParent() != null) {
                        ViewParent parent = listItemViewHolder.getMItemView().getParent();
                        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                        ((ViewGroup) parent).removeAllViews();
                    }
                    this.llListLayout.addView(listItemViewHolder.getMItemView());
                }
            }
        }

        public void bindSimpleButtonGroupCtrl() {
            SimpleButtonGroupCtrl simpleButtonGroupCtrl = new SimpleButtonGroupCtrl();
            simpleButtonGroupCtrl.registerButton(this.smallLandExitButton, 3);
            simpleButtonGroupCtrl.registerButton(this.smallLandConfirmButton, 3);
            this.simpleButtonGroupCtrl = simpleButtonGroupCtrl;
        }

        public final int getBTN_MAX_LINE() {
            return this.BTN_MAX_LINE;
        }

        public final SingleButtonWrap getBottomButtonWrap() {
            return this.bottomButtonWrap;
        }

        public final COUIButton getBtnConfirm() {
            return this.btnConfirm;
        }

        public final TextView getExitButton() {
            return this.exitButton;
        }

        public final ImageView getIvLogo() {
            return this.ivLogo;
        }

        public final View getLlContentStatementContentChild() {
            return this.llContentStatementContentChild;
        }

        public final LinearLayout getLlListLayout() {
            return this.llListLayout;
        }

        public final LinearLayout getLlStatementContentLayout() {
            return this.llStatementContentLayout;
        }

        public final RelativeLayout getRlCustomLayout() {
            return this.rlCustomLayout;
        }

        public final RelativeLayout getRlCustomParentLayout() {
            return this.rlCustomParentLayout;
        }

        public final COUIComponentMaxHeightScrollView getScrollCustomLayout() {
            return this.scrollCustomLayout;
        }

        public final COUIComponentMaxHeightScrollView getScrollText() {
            return this.scrollText;
        }

        public final COUIComponentMaxHeightScrollView getScrollTextStatementProtocol() {
            return this.scrollTextStatementProtocol;
        }

        public final SimpleButtonGroupCtrl getSimpleButtonGroupCtrl() {
            return this.simpleButtonGroupCtrl;
        }

        public final COUIMaxHeightNestedScrollView getSlStatementContentLayout() {
            return this.slStatementContentLayout;
        }

        public final COUIButtonLayout getSmallLandButtonLayout() {
            return this.smallLandButtonLayout;
        }

        public final COUIButton getSmallLandConfirmButton() {
            return this.smallLandConfirmButton;
        }

        public final COUIButton getSmallLandExitButton() {
            return this.smallLandExitButton;
        }

        public final TextView getTvLogoMessage() {
            return this.tvLogoMessage;
        }

        public final TextView getTvLogoName() {
            return this.tvLogoName;
        }

        public final TextView getTvLogoSubTitle() {
            return this.tvLogoSubTitle;
        }

        public final TextView getTvStatementProtocol() {
            return this.tvStatementProtocol;
        }

        public final TextView getTxtStatement() {
            return this.txtStatement;
        }

        public void refreshBottomButtonWarp(Configuration configuration, View view) {
            int i;
            Intrinsics.checkNotNullParameter(configuration, "configuration");
            Intrinsics.checkNotNullParameter(view, "view");
            COUIButton cOUIButton = this.btnConfirm;
            if (cOUIButton != null) {
                cOUIButton.setMaxLines(this.BTN_MAX_LINE);
            }
            TextView textView = this.exitButton;
            int i2 = 8;
            if (textView != null) {
                if (!COUIResponsiveUtils.isSmallScreenDp(configuration.screenWidthDp)) {
                    i = 8;
                } else {
                    i = 0;
                }
                textView.setVisibility(i);
            }
            COUIButton cOUIButton2 = this.btnConfirm;
            if (cOUIButton2 != null) {
                if (COUIResponsiveUtils.isSmallScreenDp(configuration.screenWidthDp)) {
                    i2 = 0;
                }
                cOUIButton2.setVisibility(i2);
            }
            SingleButtonWrap singleButtonWrap = this.bottomButtonWrap;
            if (singleButtonWrap != null) {
                singleButtonWrap.onConfigurationChanged(configuration);
            }
            TextView textView2 = this.exitButton;
            if (textView2 != null) {
                textView2.setMaxWidth(view.getContext().getResources().getDimensionPixelSize(R$dimen.coui_full_page_statement_button_width));
            }
        }

        public void refreshSimpleButtonGroupCtrl(Configuration configuration, View view) {
            int i;
            Intrinsics.checkNotNullParameter(configuration, "configuration");
            Intrinsics.checkNotNullParameter(view, "view");
            COUIButton cOUIButton = this.smallLandConfirmButton;
            if (cOUIButton != null) {
                cOUIButton.setMaxLines(this.BTN_MAX_LINE);
            }
            COUIButton cOUIButton2 = this.smallLandExitButton;
            if (cOUIButton2 != null) {
                cOUIButton2.setMaxLines(this.BTN_MAX_LINE);
            }
            SimpleButtonGroupCtrl simpleButtonGroupCtrl = this.simpleButtonGroupCtrl;
            if (simpleButtonGroupCtrl != null) {
                simpleButtonGroupCtrl.onConfigurationChanged(configuration);
            }
            COUIButtonLayout cOUIButtonLayout = this.smallLandButtonLayout;
            if (COUIResponsiveUtils.isSmallScreenDp(configuration.screenWidthDp)) {
                i = 8;
            } else {
                i = 0;
            }
            cOUIButtonLayout.setVisibility(i);
        }

        public final void setBottomButtonWrap(SingleButtonWrap singleButtonWrap) {
            this.bottomButtonWrap = singleButtonWrap;
        }

        public final void setBtnConfirm(COUIButton cOUIButton) {
            this.btnConfirm = cOUIButton;
        }

        public final void setExitButton(TextView textView) {
            this.exitButton = textView;
        }

        public final void setIvLogo(ImageView imageView) {
            Intrinsics.checkNotNullParameter(imageView, "<set-?>");
            this.ivLogo = imageView;
        }

        public final void setLlContentStatementContentChild(View view) {
            Intrinsics.checkNotNullParameter(view, "<set-?>");
            this.llContentStatementContentChild = view;
        }

        public final void setLlListLayout(LinearLayout linearLayout) {
            Intrinsics.checkNotNullParameter(linearLayout, "<set-?>");
            this.llListLayout = linearLayout;
        }

        public final void setLlStatementContentLayout(LinearLayout linearLayout) {
            this.llStatementContentLayout = linearLayout;
        }

        public final void setRlCustomLayout(RelativeLayout relativeLayout) {
            Intrinsics.checkNotNullParameter(relativeLayout, "<set-?>");
            this.rlCustomLayout = relativeLayout;
        }

        public final void setRlCustomParentLayout(RelativeLayout relativeLayout) {
            Intrinsics.checkNotNullParameter(relativeLayout, "<set-?>");
            this.rlCustomParentLayout = relativeLayout;
        }

        public final void setScrollCustomLayout(COUIComponentMaxHeightScrollView cOUIComponentMaxHeightScrollView) {
            this.scrollCustomLayout = cOUIComponentMaxHeightScrollView;
        }

        public final void setScrollText(COUIComponentMaxHeightScrollView cOUIComponentMaxHeightScrollView) {
            Intrinsics.checkNotNullParameter(cOUIComponentMaxHeightScrollView, "<set-?>");
            this.scrollText = cOUIComponentMaxHeightScrollView;
        }

        public final void setScrollTextStatementProtocol(COUIComponentMaxHeightScrollView cOUIComponentMaxHeightScrollView) {
            Intrinsics.checkNotNullParameter(cOUIComponentMaxHeightScrollView, "<set-?>");
            this.scrollTextStatementProtocol = cOUIComponentMaxHeightScrollView;
        }

        public final void setSimpleButtonGroupCtrl(SimpleButtonGroupCtrl simpleButtonGroupCtrl) {
            this.simpleButtonGroupCtrl = simpleButtonGroupCtrl;
        }

        public final void setSlStatementContentLayout(COUIMaxHeightNestedScrollView cOUIMaxHeightNestedScrollView) {
            this.slStatementContentLayout = cOUIMaxHeightNestedScrollView;
        }

        public final void setSmallLandButtonLayout(COUIButtonLayout cOUIButtonLayout) {
            Intrinsics.checkNotNullParameter(cOUIButtonLayout, "<set-?>");
            this.smallLandButtonLayout = cOUIButtonLayout;
        }

        public final void setSmallLandConfirmButton(COUIButton cOUIButton) {
            Intrinsics.checkNotNullParameter(cOUIButton, "<set-?>");
            this.smallLandConfirmButton = cOUIButton;
        }

        public final void setSmallLandExitButton(COUIButton cOUIButton) {
            Intrinsics.checkNotNullParameter(cOUIButton, "<set-?>");
            this.smallLandExitButton = cOUIButton;
        }

        public final void setTvLogoMessage(TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "<set-?>");
            this.tvLogoMessage = textView;
        }

        public final void setTvLogoName(TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "<set-?>");
            this.tvLogoName = textView;
        }

        public final void setTvLogoSubTitle(TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "<set-?>");
            this.tvLogoSubTitle = textView;
        }

        public final void setTvStatementProtocol(TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "<set-?>");
            this.tvStatementProtocol = textView;
        }

        public final void setTxtStatement(TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "<set-?>");
            this.txtStatement = textView;
        }

        public void updateLayoutUiVisibleState(List<COUIUserStatementListItem> list, View view, int i, int i2, int i3) {
            boolean z;
            if (view != null) {
                this.tvLogoMessage.setVisibility(8);
                this.ivLogo.setVisibility(8);
                this.rlCustomLayout.setVisibility(0);
                this.llListLayout.setVisibility(8);
                this.rlCustomParentLayout.setPadding(0, i2, 0, 0);
                this.tvLogoSubTitle.setPadding(0, 0, 0, 0);
                return;
            }
            if (list == null || list.isEmpty()) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                this.tvLogoMessage.setVisibility(8);
                this.ivLogo.setVisibility(0);
                this.rlCustomLayout.setVisibility(8);
                this.llListLayout.setVisibility(0);
                this.rlCustomParentLayout.setPadding(0, i2, 0, 0);
                this.tvLogoSubTitle.setPadding(0, i3, 0, 0);
                return;
            }
            this.tvLogoMessage.setVisibility(0);
            this.ivLogo.setVisibility(0);
            this.rlCustomLayout.setVisibility(8);
            this.llListLayout.setVisibility(8);
            this.rlCustomParentLayout.setPadding(0, i, 0, 0);
            this.tvLogoSubTitle.setPadding(0, i3, 0, 0);
        }
    }

    /* compiled from: COUIUserStatementDialog.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0016\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u0011J\u0010\u0010$\u001a\u00020 2\b\u0010%\u001a\u0004\u0018\u00010&R\u001a\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0011X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0017X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001c\u001a\u00020\u0017X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0019\"\u0004\b\u001e\u0010\u001b¨\u0006'"}, d2 = {"Lcom/coui/appcompat/statement/COUIUserStatementDialog$ListItemViewHolder;", "", "itemView", "Landroid/view/View;", "(Lcom/coui/appcompat/statement/COUIUserStatementDialog;Landroid/view/View;)V", "icon", "Landroid/widget/ImageView;", "getIcon", "()Landroid/widget/ImageView;", "setIcon", "(Landroid/widget/ImageView;)V", "mItemView", "getMItemView", "()Landroid/view/View;", "setMItemView", "(Landroid/view/View;)V", "mPosition", "", "getMPosition", "()I", "setMPosition", "(I)V", "message", "Landroid/widget/TextView;", "getMessage", "()Landroid/widget/TextView;", "setMessage", "(Landroid/widget/TextView;)V", "title", "getTitle", "setTitle", "bindItemData", "", MapController.ITEM_LAYER_TAG, "Lcom/coui/appcompat/statement/COUIUserStatementDialog$COUIUserStatementListItem;", "position", "bindListener", "listener", "Lcom/coui/appcompat/statement/COUIUserStatementDialog$OnItemClickListener;", "coui-support-statement_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public final class ListItemViewHolder {
        private ImageView icon;
        private View mItemView;
        private int mPosition;
        private TextView message;
        final /* synthetic */ COUIUserStatementDialog this$0;
        private TextView title;

        public ListItemViewHolder(COUIUserStatementDialog cOUIUserStatementDialog, View view) {
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.this$0 = cOUIUserStatementDialog;
            this.mItemView = view;
            View findViewById = view.findViewById(R$id.iv_statement_list_icon);
            Intrinsics.checkNotNullExpressionValue(findViewById, "itemView.findViewById(R.id.iv_statement_list_icon)");
            this.icon = (ImageView) findViewById;
            View findViewById2 = view.findViewById(R$id.tv_statement_list_title);
            Intrinsics.checkNotNullExpressionValue(findViewById2, "itemView.findViewById(R.….tv_statement_list_title)");
            this.title = (TextView) findViewById2;
            View findViewById3 = view.findViewById(R$id.tv_statement_list_message);
            Intrinsics.checkNotNullExpressionValue(findViewById3, "itemView.findViewById(R.…v_statement_list_message)");
            this.message = (TextView) findViewById3;
        }

        public static final void bindListener$lambda$0(OnItemClickListener onItemClickListener, ListItemViewHolder listItemViewHolder, View view) {
            Intrinsics.checkNotNullParameter(listItemViewHolder, "this$0");
            if (onItemClickListener != null) {
                Intrinsics.checkNotNullExpressionValue(view, "it");
                onItemClickListener.onItemClick(view, listItemViewHolder.mPosition);
            }
        }

        /* JADX WARNING: Code restructure failed: missing block: B:10:0x0030, code lost:
            if (r4 == true) goto L_0x0034;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void bindItemData(com.coui.appcompat.statement.COUIUserStatementDialog.COUIUserStatementListItem r3, int r4) {
            /*
                r2 = this;
                java.lang.String r0 = "item"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
                r2.mPosition = r4
                android.widget.TextView r4 = r2.title
                java.lang.String r0 = r3.getTitle()
                r4.setText(r0)
                android.widget.ImageView r4 = r2.icon
                android.graphics.drawable.Drawable r0 = r3.getIcon()
                r4.setImageDrawable(r0)
                java.lang.String r4 = r3.getMessage()
                if (r4 == 0) goto L_0x0046
                java.lang.String r4 = r3.getMessage()
                r0 = 0
                if (r4 == 0) goto L_0x0033
                int r4 = r4.length()
                r1 = 1
                if (r4 != 0) goto L_0x002f
                r4 = r1
                goto L_0x0030
            L_0x002f:
                r4 = r0
            L_0x0030:
                if (r4 != r1) goto L_0x0033
                goto L_0x0034
            L_0x0033:
                r1 = r0
            L_0x0034:
                if (r1 == 0) goto L_0x0037
                goto L_0x0046
            L_0x0037:
                android.widget.TextView r4 = r2.message
                java.lang.String r3 = r3.getMessage()
                r4.setText(r3)
                android.widget.TextView r2 = r2.message
                r2.setVisibility(r0)
                goto L_0x004d
            L_0x0046:
                android.widget.TextView r2 = r2.message
                r3 = 8
                r2.setVisibility(r3)
            L_0x004d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.statement.COUIUserStatementDialog.ListItemViewHolder.bindItemData(com.coui.appcompat.statement.COUIUserStatementDialog$COUIUserStatementListItem, int):void");
        }

        public final void bindListener(OnItemClickListener onItemClickListener) {
            View view = this.mItemView;
            if (view != null) {
                view.setOnClickListener(new pm2(onItemClickListener, this));
            }
        }

        public final ImageView getIcon() {
            return this.icon;
        }

        public final View getMItemView() {
            return this.mItemView;
        }

        public final int getMPosition() {
            return this.mPosition;
        }

        public final TextView getMessage() {
            return this.message;
        }

        public final TextView getTitle() {
            return this.title;
        }

        public final void setIcon(ImageView imageView) {
            Intrinsics.checkNotNullParameter(imageView, "<set-?>");
            this.icon = imageView;
        }

        public final void setMItemView(View view) {
            Intrinsics.checkNotNullParameter(view, "<set-?>");
            this.mItemView = view;
        }

        public final void setMPosition(int i) {
            this.mPosition = i;
        }

        public final void setMessage(TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "<set-?>");
            this.message = textView;
        }

        public final void setTitle(TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "<set-?>");
            this.title = textView;
        }
    }

    /* compiled from: COUIUserStatementDialog.kt */
    @Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020;H\u0002J\u0016\u0010<\u001a\u00020=2\u0006\u0010:\u001a\u00020;2\u0006\u0010>\u001a\u00020?J\u0016\u0010@\u001a\u00020=2\u0006\u0010:\u001a\u00020;2\u0006\u0010>\u001a\u00020?R\u001a\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\u00020\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\b\"\u0004\b\u0019\u0010\nR\u001a\u0010\u001a\u001a\u00020\u001bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010 \u001a\u00020\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\b\"\u0004\b\"\u0010\nR\u001c\u0010#\u001a\u0004\u0018\u00010$X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001a\u0010)\u001a\u00020*X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u001a\u0010/\u001a\u00020\fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010\u000e\"\u0004\b1\u0010\u0010R\u001a\u00102\u001a\u00020\fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010\u000e\"\u0004\b4\u0010\u0010R\u001a\u00105\u001a\u00020\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010\b\"\u0004\b7\u0010\n¨\u0006A"}, d2 = {"Lcom/coui/appcompat/statement/COUIUserStatementDialog$MINIContentViewHolder;", "", "view", "Landroid/view/View;", "(Landroid/view/View;)V", "appStatement", "Landroid/widget/TextView;", "getAppStatement", "()Landroid/widget/TextView;", "setAppStatement", "(Landroid/widget/TextView;)V", "bottomButton", "Lcom/coui/appcompat/button/COUIButton;", "getBottomButton", "()Lcom/coui/appcompat/button/COUIButton;", "setBottomButton", "(Lcom/coui/appcompat/button/COUIButton;)V", "bottomButtonWrap", "Lcom/coui/appcompat/button/SingleButtonWrap;", "getBottomButtonWrap", "()Lcom/coui/appcompat/button/SingleButtonWrap;", "setBottomButtonWrap", "(Lcom/coui/appcompat/button/SingleButtonWrap;)V", "exitButton", "getExitButton", "setExitButton", "mScrollViewComponent", "Lcom/coui/appcompat/statement/COUIComponentMaxHeightScrollView;", "getMScrollViewComponent", "()Lcom/coui/appcompat/statement/COUIComponentMaxHeightScrollView;", "setMScrollViewComponent", "(Lcom/coui/appcompat/statement/COUIComponentMaxHeightScrollView;)V", "protocolStatement", "getProtocolStatement", "setProtocolStatement", "simpleButtonGroupCtrl", "Lcom/coui/appcompat/button/SimpleButtonGroupCtrl;", "getSimpleButtonGroupCtrl", "()Lcom/coui/appcompat/button/SimpleButtonGroupCtrl;", "setSimpleButtonGroupCtrl", "(Lcom/coui/appcompat/button/SimpleButtonGroupCtrl;)V", "smallLandButtonLayout", "Lcom/coui/appcompat/button/COUIButtonLayout;", "getSmallLandButtonLayout", "()Lcom/coui/appcompat/button/COUIButtonLayout;", "setSmallLandButtonLayout", "(Lcom/coui/appcompat/button/COUIButtonLayout;)V", "smallLandConfirmButton", "getSmallLandConfirmButton", "setSmallLandConfirmButton", "smallLandexitButton", "getSmallLandexitButton", "setSmallLandexitButton", "titleView", "getTitleView", "setTitleView", "isSmallScreen", "", "configuration", "Landroid/content/res/Configuration;", "refreshMINITextSize", "", "context", "Landroid/content/Context;", "refreshSimpleButtonGroupCtrl", "coui-support-statement_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class MINIContentViewHolder {
        private TextView appStatement;
        private COUIButton bottomButton;
        private SingleButtonWrap bottomButtonWrap;
        private TextView exitButton;
        private COUIComponentMaxHeightScrollView mScrollViewComponent;
        private TextView protocolStatement;
        private SimpleButtonGroupCtrl simpleButtonGroupCtrl;
        private COUIButtonLayout smallLandButtonLayout;
        private COUIButton smallLandConfirmButton;
        private COUIButton smallLandexitButton;
        private TextView titleView;

        public MINIContentViewHolder(View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            View findViewById = view.findViewById(R$id.txt_statement);
            Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(R.id.txt_statement)");
            this.appStatement = (TextView) findViewById;
            View findViewById2 = view.findViewById(R$id.btn_confirm);
            Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(R.id.btn_confirm)");
            this.bottomButton = (COUIButton) findViewById2;
            View findViewById3 = view.findViewById(R$id.scroll_text);
            Intrinsics.checkNotNullExpressionValue(findViewById3, "findViewById(R.id.scroll_text)");
            this.mScrollViewComponent = (COUIComponentMaxHeightScrollView) findViewById3;
            View findViewById4 = view.findViewById(R$id.txt_exit);
            Intrinsics.checkNotNullExpressionValue(findViewById4, "findViewById(R.id.txt_exit)");
            this.exitButton = (TextView) findViewById4;
            View findViewById5 = view.findViewById(R$id.txt_title);
            Intrinsics.checkNotNullExpressionValue(findViewById5, "findViewById(R.id.txt_title)");
            this.titleView = (TextView) findViewById5;
            View findViewById6 = view.findViewById(R$id.statement_protocol);
            Intrinsics.checkNotNullExpressionValue(findViewById6, "findViewById(R.id.statement_protocol)");
            this.protocolStatement = (TextView) findViewById6;
            View findViewById7 = view.findViewById(R$id.small_land_button_layout);
            Intrinsics.checkNotNullExpressionValue(findViewById7, "findViewById(R.id.small_land_button_layout)");
            COUIButtonLayout cOUIButtonLayout = (COUIButtonLayout) findViewById7;
            this.smallLandButtonLayout = cOUIButtonLayout;
            cOUIButtonLayout.setLimitHeight(true);
            this.smallLandButtonLayout.setForceSmallScreenWidth(true);
            View findViewById8 = view.findViewById(R$id.small_land_btn_confirm);
            Intrinsics.checkNotNullExpressionValue(findViewById8, "findViewById(R.id.small_land_btn_confirm)");
            this.smallLandConfirmButton = (COUIButton) findViewById8;
            View findViewById9 = view.findViewById(R$id.small_land_btn_exit);
            Intrinsics.checkNotNullExpressionValue(findViewById9, "findViewById(R.id.small_land_btn_exit)");
            this.smallLandexitButton = (COUIButton) findViewById9;
        }

        private final boolean isSmallScreen(Configuration configuration) {
            if (configuration.smallestScreenWidthDp < 480) {
                return true;
            }
            return false;
        }

        public final TextView getAppStatement() {
            return this.appStatement;
        }

        public final COUIButton getBottomButton() {
            return this.bottomButton;
        }

        public final SingleButtonWrap getBottomButtonWrap() {
            return this.bottomButtonWrap;
        }

        public final TextView getExitButton() {
            return this.exitButton;
        }

        public final COUIComponentMaxHeightScrollView getMScrollViewComponent() {
            return this.mScrollViewComponent;
        }

        public final TextView getProtocolStatement() {
            return this.protocolStatement;
        }

        public final SimpleButtonGroupCtrl getSimpleButtonGroupCtrl() {
            return this.simpleButtonGroupCtrl;
        }

        public final COUIButtonLayout getSmallLandButtonLayout() {
            return this.smallLandButtonLayout;
        }

        public final COUIButton getSmallLandConfirmButton() {
            return this.smallLandConfirmButton;
        }

        public final COUIButton getSmallLandexitButton() {
            return this.smallLandexitButton;
        }

        public final TextView getTitleView() {
            return this.titleView;
        }

        public final void refreshMINITextSize(Configuration configuration, Context context) {
            View view;
            COUIButton cOUIButton;
            Intrinsics.checkNotNullParameter(configuration, "configuration");
            Intrinsics.checkNotNullParameter(context, "context");
            int i = 1;
            if (((float) configuration.screenWidthDp) < COUIStatementPanelStateChangeListener.Companion.getSCREN_DP_MINI_WIDTH().getValue()) {
                SimpleButtonGroupCtrl simpleButtonGroupCtrl = this.simpleButtonGroupCtrl;
                if (simpleButtonGroupCtrl != null) {
                    simpleButtonGroupCtrl.release();
                }
                SingleButtonWrap singleButtonWrap = this.bottomButtonWrap;
                if (singleButtonWrap != null) {
                    singleButtonWrap.release();
                }
                COUIButton cOUIButton2 = this.bottomButton;
                if (cOUIButton2 != null) {
                    cOUIButton2.setTextSize(1, 16.0f);
                    COUIChangeTextUtil.adaptFontSize(cOUIButton2, 4);
                }
                COUIButton cOUIButton3 = this.smallLandexitButton;
                cOUIButton3.setTextSize(1, 16.0f);
                COUIChangeTextUtil.adaptFontSize(cOUIButton3, 4);
                COUIButton cOUIButton4 = this.smallLandConfirmButton;
                cOUIButton4.setTextSize(1, 16.0f);
                COUIChangeTextUtil.adaptFontSize(cOUIButton4, 4);
            } else {
                SimpleButtonGroupCtrl simpleButtonGroupCtrl2 = this.simpleButtonGroupCtrl;
                if (simpleButtonGroupCtrl2 == null || simpleButtonGroupCtrl2.getSingleButtonWrapListSize() != 0) {
                    i = 0;
                }
                if (i != 0) {
                    SimpleButtonGroupCtrl simpleButtonGroupCtrl3 = this.simpleButtonGroupCtrl;
                    if (simpleButtonGroupCtrl3 != null) {
                        simpleButtonGroupCtrl3.registerButton(this.smallLandexitButton, 3);
                    }
                    SimpleButtonGroupCtrl simpleButtonGroupCtrl4 = this.simpleButtonGroupCtrl;
                    if (simpleButtonGroupCtrl4 != null) {
                        simpleButtonGroupCtrl4.registerButton(this.smallLandConfirmButton, 3);
                    }
                }
                SingleButtonWrap singleButtonWrap2 = this.bottomButtonWrap;
                if (singleButtonWrap2 != null) {
                    view = singleButtonWrap2.getProcessView();
                } else {
                    view = null;
                }
                if (view == null && (cOUIButton = this.bottomButton) != null) {
                    this.bottomButtonWrap = new SingleButtonWrap(cOUIButton, 0);
                }
                i = 2;
            }
            TextView textView = this.exitButton;
            if (textView != null) {
                textView.setTextSize(i, 16.0f);
                COUIChangeTextUtil.adaptFontSize(textView, 4);
            }
            TextView textView2 = this.titleView;
            if (textView2 != null) {
                textView2.setTextSize(i, 18.0f);
            }
            TextView textView3 = this.appStatement;
            if (textView3 != null) {
                textView3.setTextSize(i, 14.0f);
            }
            TextView textView4 = this.protocolStatement;
            if (textView4 != null) {
                textView4.setTextSize(i, 14.0f);
            }
            TextView textView5 = this.appStatement;
            if (textView5 != null) {
                COUIChangeTextUtil.adaptFontSize(textView5, 2);
            }
            TextView textView6 = this.protocolStatement;
            if (textView6 != null) {
                COUIChangeTextUtil.adaptFontSize(textView6, 2);
            }
        }

        public final void refreshSimpleButtonGroupCtrl(Configuration configuration, Context context) {
            boolean z;
            View view;
            int i;
            int i2;
            SingleButtonWrap singleButtonWrap;
            SimpleButtonGroupCtrl simpleButtonGroupCtrl;
            Intrinsics.checkNotNullParameter(configuration, "configuration");
            Intrinsics.checkNotNullParameter(context, "context");
            SimpleButtonGroupCtrl simpleButtonGroupCtrl2 = this.simpleButtonGroupCtrl;
            boolean z2 = true;
            int i3 = 0;
            if (simpleButtonGroupCtrl2 == null || simpleButtonGroupCtrl2.getSingleButtonWrapListSize() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (!z && (simpleButtonGroupCtrl = this.simpleButtonGroupCtrl) != null) {
                simpleButtonGroupCtrl.onConfigurationChanged(configuration);
            }
            SingleButtonWrap singleButtonWrap2 = this.bottomButtonWrap;
            if (singleButtonWrap2 != null) {
                view = singleButtonWrap2.getProcessView();
            } else {
                view = null;
            }
            if (!(view == null || (singleButtonWrap = this.bottomButtonWrap) == null)) {
                singleButtonWrap.onConfigurationChanged(configuration);
            }
            Configuration configuration2 = context.getResources().getConfiguration();
            Intrinsics.checkNotNullExpressionValue(configuration2, "context.resources.configuration");
            if (!isSmallScreen(configuration2) || COUIPanelMultiWindowUtils.isPortrait(context)) {
                z2 = false;
            }
            TextView textView = this.exitButton;
            if (z2) {
                i = 8;
            } else {
                i = 0;
            }
            textView.setVisibility(i);
            COUIButton cOUIButton = this.bottomButton;
            if (z2) {
                i2 = 8;
            } else {
                i2 = 0;
            }
            cOUIButton.setVisibility(i2);
            COUIButtonLayout cOUIButtonLayout = this.smallLandButtonLayout;
            if (!z2) {
                i3 = 8;
            }
            cOUIButtonLayout.setVisibility(i3);
        }

        public final void setAppStatement(TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "<set-?>");
            this.appStatement = textView;
        }

        public final void setBottomButton(COUIButton cOUIButton) {
            Intrinsics.checkNotNullParameter(cOUIButton, "<set-?>");
            this.bottomButton = cOUIButton;
        }

        public final void setBottomButtonWrap(SingleButtonWrap singleButtonWrap) {
            this.bottomButtonWrap = singleButtonWrap;
        }

        public final void setExitButton(TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "<set-?>");
            this.exitButton = textView;
        }

        public final void setMScrollViewComponent(COUIComponentMaxHeightScrollView cOUIComponentMaxHeightScrollView) {
            Intrinsics.checkNotNullParameter(cOUIComponentMaxHeightScrollView, "<set-?>");
            this.mScrollViewComponent = cOUIComponentMaxHeightScrollView;
        }

        public final void setProtocolStatement(TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "<set-?>");
            this.protocolStatement = textView;
        }

        public final void setSimpleButtonGroupCtrl(SimpleButtonGroupCtrl simpleButtonGroupCtrl) {
            this.simpleButtonGroupCtrl = simpleButtonGroupCtrl;
        }

        public final void setSmallLandButtonLayout(COUIButtonLayout cOUIButtonLayout) {
            Intrinsics.checkNotNullParameter(cOUIButtonLayout, "<set-?>");
            this.smallLandButtonLayout = cOUIButtonLayout;
        }

        public final void setSmallLandConfirmButton(COUIButton cOUIButton) {
            Intrinsics.checkNotNullParameter(cOUIButton, "<set-?>");
            this.smallLandConfirmButton = cOUIButton;
        }

        public final void setSmallLandexitButton(COUIButton cOUIButton) {
            Intrinsics.checkNotNullParameter(cOUIButton, "<set-?>");
            this.smallLandexitButton = cOUIButton;
        }

        public final void setTitleView(TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "<set-?>");
            this.titleView = textView;
        }
    }

    /* compiled from: COUIUserStatementDialog.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u0005H\u0002J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJp\u0010\r\u001a\u00020\n2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\bJ\u0006\u0010\u001b\u001a\u00020\nJ@\u0010\u001c\u001a\u00020\n2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\f2\u0006\u0010 \u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u0005J6\u0010!\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\f2\u0006\u0010#\u001a\u00020\f2\u0006\u0010$\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\fJ\u0006\u0010%\u001a\u00020\n¨\u0006&"}, d2 = {"Lcom/coui/appcompat/statement/COUIUserStatementDialog$NormalContentViewHolder;", "Lcom/coui/appcompat/statement/COUIUserStatementDialog$ContentViewHolder;", "view", "Landroid/view/View;", "context", "Landroid/content/Context;", "(Landroid/view/View;Landroid/content/Context;)V", "isLargeScreenLayoutSize", "", "updateExpandScrollUI", "", "customLayoutMinHeight", "", "updateLogoPaddingTop", "list", "", "Lcom/coui/appcompat/statement/COUIUserStatementDialog$COUIUserStatementListItem;", "customView", "panelPaddingTopMin", "paddingScrollStart", "paddingScrollEnd", "contentPaddingEnd", "panelMarginTop", "panelHeight", "panelWidth", "isMultiLine", "isMinPanelHeight", "updateNormalFoldingScrollUI", "updateScrollTextMaxHeight", "configuration", "Landroid/content/res/Configuration;", "normalHeight", "maxHeight", "updateSplitScreenLogoPaddingTop", "panelPaddingTop", "paddingScrollTop", "paddingScrollBottom", "updateSplitScreenScrollTextMaxHeight", "coui-support-statement_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class NormalContentViewHolder extends ContentViewHolder {
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public NormalContentViewHolder(View view, Context context) {
            super(view, context);
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(context, "context");
        }

        private final boolean isLargeScreenLayoutSize(Context context) {
            if (!COUIResponsiveUtils.isLargeScreenDp(context.getResources().getConfiguration().screenHeightDp) || !COUIResponsiveUtils.isMediumScreenDp(context.getResources().getConfiguration().screenWidthDp)) {
                return false;
            }
            return true;
        }

        public final void updateExpandScrollUI(int i) {
            boolean z;
            int layoutDirection = getLlContentStatementContentChild().getContext().getResources().getConfiguration().getLayoutDirection();
            LinearLayout llStatementContentLayout = getLlStatementContentLayout();
            if (llStatementContentLayout != null) {
                llStatementContentLayout.removeAllViews();
            }
            COUIMaxHeightNestedScrollView slStatementContentLayout = getSlStatementContentLayout();
            if (slStatementContentLayout == null || slStatementContentLayout.getChildCount() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                View llContentStatementContentChild = getLlContentStatementContentChild();
                COUIMaxHeightNestedScrollView slStatementContentLayout2 = getSlStatementContentLayout();
                if (slStatementContentLayout2 != null) {
                    slStatementContentLayout2.addView(llContentStatementContentChild);
                }
                if (llContentStatementContentChild.getLayoutParams() != null) {
                    ViewGroup.LayoutParams layoutParams = llContentStatementContentChild.getLayoutParams();
                    Intrinsics.checkNotNullExpressionValue(layoutParams, "layoutParams");
                    layoutParams.width = -1;
                    layoutParams.height = -2;
                    llContentStatementContentChild.setLayoutParams(layoutParams);
                }
            }
            getLlContentStatementContentChild().setLayoutDirection(layoutDirection);
            COUIComponentMaxHeightScrollView scrollCustomLayout = getScrollCustomLayout();
            if (scrollCustomLayout != null) {
                scrollCustomLayout.setMinHeight(i);
            }
            COUIComponentMaxHeightScrollView scrollCustomLayout2 = getScrollCustomLayout();
            if (scrollCustomLayout2 != null) {
                scrollCustomLayout2.setMaxHeight(-1);
            }
            COUIMaxHeightNestedScrollView slStatementContentLayout3 = getSlStatementContentLayout();
            if (slStatementContentLayout3 != null) {
                slStatementContentLayout3.setVisibility(0);
            }
            LinearLayout llStatementContentLayout2 = getLlStatementContentLayout();
            if (llStatementContentLayout2 != null) {
                llStatementContentLayout2.setVisibility(8);
            }
        }

        /* JADX WARNING: Code restructure failed: missing block: B:16:0x0045, code lost:
            if (r2 != false) goto L_0x0047;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void updateLogoPaddingTop(java.util.List<com.coui.appcompat.statement.COUIUserStatementDialog.COUIUserStatementListItem> r1, android.view.View r2, int r3, int r4, int r5, android.content.Context r6, int r7, int r8, int r9, int r10, boolean r11, boolean r12) {
            /*
                r0 = this;
                java.lang.String r8 = "context"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r8)
                android.content.res.Resources r8 = r6.getResources()
                android.content.res.Configuration r8 = r8.getConfiguration()
                int r8 = r8.screenWidthDp
                boolean r8 = com.coui.appcompat.grid.COUIResponsiveUtils.isSmallScreenDp(r8)
                r9 = 0
                if (r8 == 0) goto L_0x0027
                android.content.res.Resources r6 = r6.getResources()
                if (r6 == 0) goto L_0x0037
                int r8 = com.support.statement.R$dimen.coui_component_statement_margin_top_small_screen_max
                int r6 = r6.getDimensionPixelSize(r8)
                java.lang.Integer r9 = java.lang.Integer.valueOf(r6)
                goto L_0x0037
            L_0x0027:
                android.content.res.Resources r6 = r6.getResources()
                if (r6 == 0) goto L_0x0037
                int r8 = com.support.statement.R$dimen.coui_component_statement_margin_top_big_screen_max
                int r6 = r6.getDimensionPixelSize(r8)
                java.lang.Integer r9 = java.lang.Integer.valueOf(r6)
            L_0x0037:
                r6 = 0
                if (r2 != 0) goto L_0x0051
                if (r1 == 0) goto L_0x0047
                boolean r1 = r1.isEmpty()
                r2 = 1
                if (r1 != r2) goto L_0x0044
                goto L_0x0045
            L_0x0044:
                r2 = r6
            L_0x0045:
                if (r2 == 0) goto L_0x0051
            L_0x0047:
                if (r12 != 0) goto L_0x0051
                if (r11 != 0) goto L_0x0051
                if (r9 == 0) goto L_0x0051
                int r3 = r9.intValue()
            L_0x0051:
                android.view.View r1 = r0.getLlContentStatementContentChild()
                r1.setPaddingRelative(r6, r3, r7, r6)
                com.coui.appcompat.dialog.widget.COUIMaxHeightNestedScrollView r0 = r0.getSlStatementContentLayout()
                if (r0 == 0) goto L_0x0061
                r0.setPaddingRelative(r4, r6, r5, r6)
            L_0x0061:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.statement.COUIUserStatementDialog.NormalContentViewHolder.updateLogoPaddingTop(java.util.List, android.view.View, int, int, int, android.content.Context, int, int, int, int, boolean, boolean):void");
        }

        public final void updateNormalFoldingScrollUI() {
            boolean z;
            COUIMaxHeightNestedScrollView slStatementContentLayout = getSlStatementContentLayout();
            if (slStatementContentLayout != null) {
                slStatementContentLayout.removeAllViews();
            }
            LinearLayout llStatementContentLayout = getLlStatementContentLayout();
            if (llStatementContentLayout == null || llStatementContentLayout.getChildCount() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                View llContentStatementContentChild = getLlContentStatementContentChild();
                LinearLayout llStatementContentLayout2 = getLlStatementContentLayout();
                if (llStatementContentLayout2 != null) {
                    llStatementContentLayout2.addView(llContentStatementContentChild);
                }
                if (llContentStatementContentChild.getLayoutParams() != null) {
                    ViewGroup.LayoutParams layoutParams = llContentStatementContentChild.getLayoutParams();
                    Intrinsics.checkNotNullExpressionValue(layoutParams, "layoutParams");
                    layoutParams.width = -1;
                    layoutParams.height = -1;
                    llContentStatementContentChild.setLayoutParams(layoutParams);
                }
            }
            COUIComponentMaxHeightScrollView scrollCustomLayout = getScrollCustomLayout();
            if (scrollCustomLayout != null) {
                scrollCustomLayout.setMinHeight(0);
            }
            COUIComponentMaxHeightScrollView scrollCustomLayout2 = getScrollCustomLayout();
            if (scrollCustomLayout2 != null) {
                scrollCustomLayout2.setMaxHeight(-1);
            }
            COUIMaxHeightNestedScrollView slStatementContentLayout2 = getSlStatementContentLayout();
            if (slStatementContentLayout2 != null) {
                slStatementContentLayout2.setVisibility(8);
            }
            LinearLayout llStatementContentLayout3 = getLlStatementContentLayout();
            if (llStatementContentLayout3 != null) {
                llStatementContentLayout3.setVisibility(0);
            }
        }

        /* JADX WARNING: Code restructure failed: missing block: B:8:0x0017, code lost:
            if (r3 != false) goto L_0x0019;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void updateScrollTextMaxHeight(java.util.List<com.coui.appcompat.statement.COUIUserStatementDialog.COUIUserStatementListItem> r2, android.view.View r3, android.content.res.Configuration r4, int r5, int r6, android.content.Context r7) {
            /*
                r1 = this;
                java.lang.String r0 = "configuration"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                java.lang.String r0 = "context"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                if (r3 != 0) goto L_0x0029
                if (r2 == 0) goto L_0x0019
                boolean r2 = r2.isEmpty()
                r3 = 1
                if (r2 != r3) goto L_0x0016
                goto L_0x0017
            L_0x0016:
                r3 = 0
            L_0x0017:
                if (r3 == 0) goto L_0x0029
            L_0x0019:
                int r2 = r4.screenWidthDp
                boolean r2 = com.coui.appcompat.grid.COUIResponsiveUtils.isSmallScreenDp(r2)
                if (r2 == 0) goto L_0x0029
                com.coui.appcompat.statement.COUIComponentMaxHeightScrollView r2 = r1.getScrollText()
                r2.setMaxHeight(r6)
                goto L_0x0030
            L_0x0029:
                com.coui.appcompat.statement.COUIComponentMaxHeightScrollView r2 = r1.getScrollText()
                r2.setMaxHeight(r5)
            L_0x0030:
                com.coui.appcompat.statement.COUIComponentMaxHeightScrollView r1 = r1.getScrollTextStatementProtocol()
                android.content.res.Resources r2 = r7.getResources()
                int r3 = com.support.statement.R$dimen.coui_component_statement_scroll_text_statement_protocol_max_height
                int r2 = r2.getDimensionPixelSize(r3)
                r1.setMaxHeight(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.statement.COUIUserStatementDialog.NormalContentViewHolder.updateScrollTextMaxHeight(java.util.List, android.view.View, android.content.res.Configuration, int, int, android.content.Context):void");
        }

        public final void updateSplitScreenLogoPaddingTop(int i, int i2, int i3, int i4, int i5, int i6) {
            getLlContentStatementContentChild().setPaddingRelative(0, i, i6, 0);
            COUIMaxHeightNestedScrollView slStatementContentLayout = getSlStatementContentLayout();
            if (slStatementContentLayout != null) {
                slStatementContentLayout.setPaddingRelative(i4, i2, i5, i3);
            }
        }

        public final void updateSplitScreenScrollTextMaxHeight() {
            getScrollText().setMaxHeight(-1);
            COUIComponentMaxHeightScrollView scrollTextStatementProtocol = getScrollTextStatementProtocol();
            if (scrollTextStatementProtocol != null) {
                scrollTextStatementProtocol.setMaxHeight(-1);
            }
        }
    }

    /* compiled from: COUIUserStatementDialog.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u0005"}, d2 = {"Lcom/coui/appcompat/statement/COUIUserStatementDialog$OnButtonClickListener;", "", "onBottomButtonClick", "", "onExitButtonClick", "coui-support-statement_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public interface OnButtonClickListener {
        void onBottomButtonClick();

        void onExitButtonClick();
    }

    /* compiled from: COUIUserStatementDialog.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, d2 = {"Lcom/coui/appcompat/statement/COUIUserStatementDialog$OnItemClickListener;", "", "onItemClick", "", "view", "Landroid/view/View;", "position", "", "coui-support-statement_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public interface OnItemClickListener {
        void onItemClick(View view, int i);
    }

    /* compiled from: COUIUserStatementDialog.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\f"}, d2 = {"Lcom/coui/appcompat/statement/COUIUserStatementDialog$SmallLandContentViewHolder;", "Lcom/coui/appcompat/statement/COUIUserStatementDialog$ContentViewHolder;", "view", "Landroid/view/View;", "context", "Landroid/content/Context;", "(Landroid/view/View;Landroid/content/Context;)V", "bindSimpleButtonGroupCtrl", "", "refreshSimpleButtonGroupCtrl", "configuration", "Landroid/content/res/Configuration;", "coui-support-statement_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class SmallLandContentViewHolder extends ContentViewHolder {
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public SmallLandContentViewHolder(View view, Context context) {
            super(view, context);
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(context, "context");
        }

        @Override // com.coui.appcompat.statement.COUIUserStatementDialog.ContentViewHolder
        public void bindSimpleButtonGroupCtrl() {
            COUIButton smallLandConfirmButton = getSmallLandConfirmButton();
            smallLandConfirmButton.setTextSize(1, 16.0f);
            COUIChangeTextUtil.adaptFontSize(smallLandConfirmButton, 4);
            COUIButton smallLandExitButton = getSmallLandExitButton();
            smallLandExitButton.setTextSize(1, 16.0f);
            COUIChangeTextUtil.adaptFontSize(smallLandExitButton, 4);
        }

        @Override // com.coui.appcompat.statement.COUIUserStatementDialog.ContentViewHolder
        public void refreshSimpleButtonGroupCtrl(Configuration configuration, View view) {
            Intrinsics.checkNotNullParameter(configuration, "configuration");
            Intrinsics.checkNotNullParameter(view, "view");
        }
    }

    /* compiled from: COUIUserStatementDialog.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010\u0003R\u001a\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\u0013\u0010\u0010R\u001a\u0010\u0014\u001a\u00020\u0015X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u00020\u0015X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0017\"\u0004\b\u001c\u0010\u0019R\u001a\u0010\u001d\u001a\u00020\u001eX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001a\u0010#\u001a\u00020$X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001a\u0010)\u001a\u00020\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\b\"\u0004\b+\u0010\n¨\u0006/"}, d2 = {"Lcom/coui/appcompat/statement/COUIUserStatementDialog$TinyContentViewHolder;", "", "view", "Landroid/view/View;", "(Landroid/view/View;)V", "appStatementTiny", "Landroid/widget/TextView;", "getAppStatementTiny", "()Landroid/widget/TextView;", "setAppStatementTiny", "(Landroid/widget/TextView;)V", "btnConfirmTiny", "Lcom/coui/appcompat/button/COUIButton;", "getBtnConfirmTiny", "()Lcom/coui/appcompat/button/COUIButton;", "setBtnConfirmTiny", "(Lcom/coui/appcompat/button/COUIButton;)V", "btnExitTiny", "getBtnExitTiny", "setBtnExitTiny", "customFunctionalAreaTiny", "Landroidx/appcompat/widget/LinearLayoutCompat;", "getCustomFunctionalAreaTiny", "()Landroidx/appcompat/widget/LinearLayoutCompat;", "setCustomFunctionalAreaTiny", "(Landroidx/appcompat/widget/LinearLayoutCompat;)V", "customFunctionalAreaWrapperTiny", "getCustomFunctionalAreaWrapperTiny", "setCustomFunctionalAreaWrapperTiny", "rlTextTiny", "Landroid/widget/RelativeLayout;", "getRlTextTiny", "()Landroid/widget/RelativeLayout;", "setRlTextTiny", "(Landroid/widget/RelativeLayout;)V", "scrollButtonTiny", "Landroid/widget/ScrollView;", "getScrollButtonTiny", "()Landroid/widget/ScrollView;", "setScrollButtonTiny", "(Landroid/widget/ScrollView;)V", "titleTiny", "getTitleTiny", "setTitleTiny", "refreshTinyContentViewHolder", "", "customViewTiny", "coui-support-statement_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class TinyContentViewHolder {
        private TextView appStatementTiny;
        private COUIButton btnConfirmTiny;
        private COUIButton btnExitTiny;
        private LinearLayoutCompat customFunctionalAreaTiny;
        private LinearLayoutCompat customFunctionalAreaWrapperTiny;
        private RelativeLayout rlTextTiny;
        private ScrollView scrollButtonTiny;
        private TextView titleTiny;

        public TinyContentViewHolder(View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            View findViewById = view.findViewById(R$id.rl_text_tiny);
            Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(R.id.rl_text_tiny)");
            this.rlTextTiny = (RelativeLayout) findViewById;
            View findViewById2 = view.findViewById(R$id.txt_title_tiny);
            Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(R.id.txt_title_tiny)");
            this.titleTiny = (TextView) findViewById2;
            View findViewById3 = view.findViewById(R$id.txt_statement_tiny);
            Intrinsics.checkNotNullExpressionValue(findViewById3, "findViewById(R.id.txt_statement_tiny)");
            this.appStatementTiny = (TextView) findViewById3;
            View findViewById4 = view.findViewById(R$id.scroll_button_tiny);
            Intrinsics.checkNotNullExpressionValue(findViewById4, "findViewById(R.id.scroll_button_tiny)");
            this.scrollButtonTiny = (ScrollView) findViewById4;
            View findViewById5 = view.findViewById(R$id.btn_confirm_tiny);
            Intrinsics.checkNotNullExpressionValue(findViewById5, "findViewById(R.id.btn_confirm_tiny)");
            this.btnConfirmTiny = (COUIButton) findViewById5;
            View findViewById6 = view.findViewById(R$id.txt_exit_tiny);
            Intrinsics.checkNotNullExpressionValue(findViewById6, "findViewById(R.id.txt_exit_tiny)");
            this.btnExitTiny = (COUIButton) findViewById6;
            View findViewById7 = view.findViewById(R$id.custom_functional_area_wrapper);
            Intrinsics.checkNotNullExpressionValue(findViewById7, "findViewById(R.id.custom_functional_area_wrapper)");
            this.customFunctionalAreaWrapperTiny = (LinearLayoutCompat) findViewById7;
            View findViewById8 = view.findViewById(R$id.custom_functional_area);
            Intrinsics.checkNotNullExpressionValue(findViewById8, "findViewById(R.id.custom_functional_area)");
            this.customFunctionalAreaTiny = (LinearLayoutCompat) findViewById8;
        }

        public final TextView getAppStatementTiny() {
            return this.appStatementTiny;
        }

        public final COUIButton getBtnConfirmTiny() {
            return this.btnConfirmTiny;
        }

        public final COUIButton getBtnExitTiny() {
            return this.btnExitTiny;
        }

        public final LinearLayoutCompat getCustomFunctionalAreaTiny() {
            return this.customFunctionalAreaTiny;
        }

        public final LinearLayoutCompat getCustomFunctionalAreaWrapperTiny() {
            return this.customFunctionalAreaWrapperTiny;
        }

        public final RelativeLayout getRlTextTiny() {
            return this.rlTextTiny;
        }

        public final ScrollView getScrollButtonTiny() {
            return this.scrollButtonTiny;
        }

        public final TextView getTitleTiny() {
            return this.titleTiny;
        }

        public final void refreshTinyContentViewHolder(View view) {
            if (view != null) {
                this.customFunctionalAreaWrapperTiny.setVisibility(0);
            } else {
                this.customFunctionalAreaWrapperTiny.setVisibility(8);
            }
        }

        public final void setAppStatementTiny(TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "<set-?>");
            this.appStatementTiny = textView;
        }

        public final void setBtnConfirmTiny(COUIButton cOUIButton) {
            Intrinsics.checkNotNullParameter(cOUIButton, "<set-?>");
            this.btnConfirmTiny = cOUIButton;
        }

        public final void setBtnExitTiny(COUIButton cOUIButton) {
            Intrinsics.checkNotNullParameter(cOUIButton, "<set-?>");
            this.btnExitTiny = cOUIButton;
        }

        public final void setCustomFunctionalAreaTiny(LinearLayoutCompat linearLayoutCompat) {
            Intrinsics.checkNotNullParameter(linearLayoutCompat, "<set-?>");
            this.customFunctionalAreaTiny = linearLayoutCompat;
        }

        public final void setCustomFunctionalAreaWrapperTiny(LinearLayoutCompat linearLayoutCompat) {
            Intrinsics.checkNotNullParameter(linearLayoutCompat, "<set-?>");
            this.customFunctionalAreaWrapperTiny = linearLayoutCompat;
        }

        public final void setRlTextTiny(RelativeLayout relativeLayout) {
            Intrinsics.checkNotNullParameter(relativeLayout, "<set-?>");
            this.rlTextTiny = relativeLayout;
        }

        public final void setScrollButtonTiny(ScrollView scrollView) {
            Intrinsics.checkNotNullParameter(scrollView, "<set-?>");
            this.scrollButtonTiny = scrollView;
        }

        public final void setTitleTiny(TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "<set-?>");
            this.titleTiny = textView;
        }
    }

    /* compiled from: COUIUserStatementDialog.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[COUIStatementPanelStateChangeListener.PanelStatusTypeEnum.values().length];
            try {
                iArr[COUIStatementPanelStateChangeListener.PanelStatusTypeEnum.NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[COUIStatementPanelStateChangeListener.PanelStatusTypeEnum.SMALL_LAND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[COUIStatementPanelStateChangeListener.PanelStatusTypeEnum.SPLIT_SCREEN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[COUIStatementPanelStateChangeListener.PanelStatusTypeEnum.TINY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public COUIUserStatementDialog(Context context) {
        this(context, 0, 0.0f, 0.0f, 14, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void addOnLayoutChangeListenerToScrollText(CharSequence charSequence, CharSequence charSequence2, ContentViewHolder contentViewHolder) {
        contentViewHolder.getTxtStatement().setText(charSequence);
        contentViewHolder.getTvStatementProtocol().setText("");
        if (!TextUtils.isEmpty(charSequence2)) {
            contentViewHolder.getTxtStatement().append(charSequence2);
        }
        if ((contentViewHolder instanceof NormalContentViewHolder) && this.layoutChangeListenerFromNormal == null) {
            this.layoutChangeListenerFromNormal = initLayoutChangeListener(charSequence, charSequence2, contentViewHolder);
            contentViewHolder.getScrollText().addOnLayoutChangeListener(this.layoutChangeListenerFromNormal);
        }
        if ((contentViewHolder instanceof SmallLandContentViewHolder) && this.layoutChangeListenerFromSmallLand == null) {
            this.layoutChangeListenerFromSmallLand = initLayoutChangeListener(charSequence, charSequence2, contentViewHolder);
            contentViewHolder.getScrollText().addOnLayoutChangeListener(this.layoutChangeListenerFromSmallLand);
        }
    }

    private final void changePanelState(COUIStatementPanelStateChangeListener.PanelStatusTypeEnum panelStatusTypeEnum, Configuration configuration) {
        int i = WhenMappings.$EnumSwitchMapping$0[panelStatusTypeEnum.ordinal()];
        if (i == 1) {
            this.changeEnumUIListener.initNormalContentView(configuration, this.mEnumPanelStatusType);
            this.changeEnumUIListener.updateNormalContentView(configuration);
        } else if (i == 2) {
            this.changeEnumUIListener.initSmallLandContentView(configuration, this.mEnumPanelStatusType);
            this.changeEnumUIListener.updateSmallLandContentView(configuration);
        } else if (i == 3) {
            this.changeEnumUIListener.initSplitScreenContentView(configuration, this.mEnumPanelStatusType);
            this.changeEnumUIListener.updateSplitScreenContentView(configuration);
        } else if (i != 4) {
            this.changeEnumUIListener.initMINIContentView(configuration, this.mEnumPanelStatusType);
            this.changeEnumUIListener.updateMINIContentView(configuration);
        } else {
            this.changeEnumUIListener.initTinyContentView(configuration, this.mEnumPanelStatusType);
            this.changeEnumUIListener.updateTinyContentView(configuration);
        }
        this.mEnumPanelStatusType = panelStatusTypeEnum;
    }

    private final void checkPanelStatus(Configuration configuration) {
        if (COUIResponsiveUtils.isSmallScreenDp(configuration.screenWidthDp) && ((float) configuration.screenWidthDp) < COUIStatementPanelStateChangeListener.Companion.getSCREN_DP_MINI_WIDTH().getValue()) {
            changePanelState(COUIStatementPanelStateChangeListener.PanelStatusTypeEnum.TINY, configuration);
        } else if (!this.isFullPage) {
            changePanelState(COUIStatementPanelStateChangeListener.PanelStatusTypeEnum.MINI, configuration);
        } else {
            if (!COUIPanelMultiWindowUtils.isInMultiWindowMode(COUIPanelMultiWindowUtils.contextToActivity(getContext())) && configuration.orientation == 2) {
                int i = configuration.screenLayout;
                if ((i & 15) == 2 && (i & 48) == 32) {
                    super.setIsShowInMaxHeight(this.isFullPage);
                    setIsInTinyScreen(false, false);
                    changePanelState(COUIStatementPanelStateChangeListener.PanelStatusTypeEnum.SMALL_LAND, configuration);
                    return;
                }
            }
            if (((float) configuration.screenHeightDp) <= COUIStatementPanelStateChangeListener.Companion.getSCREN_DP_SPLIT_HEIGHT().getValue()) {
                super.setIsShowInMaxHeight(this.isFullPage);
                setIsInTinyScreen(false, false);
                changePanelState(COUIStatementPanelStateChangeListener.PanelStatusTypeEnum.SPLIT_SCREEN, configuration);
                return;
            }
            super.setIsShowInMaxHeight(this.isFullPage);
            setIsInTinyScreen(false, false);
            changePanelState(COUIStatementPanelStateChangeListener.PanelStatusTypeEnum.NORMAL, configuration);
        }
    }

    private final int getPanelHeight() {
        View findViewById;
        Window window = getWindow();
        if (window == null || (findViewById = window.findViewById(com.support.appcompat.R$id.design_bottom_sheet)) == null) {
            return 0;
        }
        return findViewById.getHeight();
    }

    private final int getPanelWidth() {
        View findViewById;
        Window window = getWindow();
        if (window == null || (findViewById = window.findViewById(com.support.appcompat.R$id.design_bottom_sheet)) == null) {
            return 0;
        }
        return findViewById.getWidth();
    }

    private final View.OnLayoutChangeListener initLayoutChangeListener(CharSequence charSequence, CharSequence charSequence2, ContentViewHolder contentViewHolder) {
        return new View.OnLayoutChangeListener(this, charSequence, charSequence2) { // from class: com.oplus.aiunit.vision.hm2
            public final /* synthetic */ COUIUserStatementDialog b;
            public final /* synthetic */ CharSequence c;
            public final /* synthetic */ CharSequence d;

            {
                this.b = r2;
                this.c = r3;
                this.d = r4;
            }

            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                COUIUserStatementDialog.initLayoutChangeListener$lambda$40(COUIUserStatementDialog.ContentViewHolder.this, this.b, this.c, this.d, view, i, i2, i3, i4, i5, i6, i7, i8);
            }
        };
    }

    public static final void initLayoutChangeListener$lambda$40(ContentViewHolder contentViewHolder, COUIUserStatementDialog cOUIUserStatementDialog, CharSequence charSequence, CharSequence charSequence2, View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        Intrinsics.checkNotNullParameter(contentViewHolder, "$viewHolder");
        Intrinsics.checkNotNullParameter(cOUIUserStatementDialog, "this$0");
        view.post(new fm2(0, contentViewHolder, cOUIUserStatementDialog, charSequence, charSequence2));
    }

    public static final void initLayoutChangeListener$lambda$40$lambda$39(ContentViewHolder contentViewHolder, COUIUserStatementDialog cOUIUserStatementDialog, CharSequence charSequence, CharSequence charSequence2) {
        int i;
        Dp dp;
        boolean z;
        boolean z2;
        NormalContentViewHolder normalContentViewHolder;
        int i2;
        Intrinsics.checkNotNullParameter(contentViewHolder, "$viewHolder");
        Intrinsics.checkNotNullParameter(cOUIUserStatementDialog, "this$0");
        int i3 = 8;
        int i4 = 0;
        if (contentViewHolder instanceof SmallLandContentViewHolder) {
            COUIComponentMaxHeightScrollView scrollText = contentViewHolder.getScrollText();
            if (!TextUtils.isEmpty(contentViewHolder.getTxtStatement().getText())) {
                i3 = 0;
            }
            scrollText.setVisibility(i3);
            return;
        }
        if (TextUtils.isEmpty(contentViewHolder.getTvStatementProtocol().getText())) {
            i = 0;
        } else {
            i = contentViewHolder.getTvStatementProtocol().getMeasuredHeight();
        }
        int panelWidth = ((cOUIUserStatementDialog.getPanelWidth() - cOUIUserStatementDialog.panelStartPadding) - cOUIUserStatementDialog.panelEndPadding) - cOUIUserStatementDialog.contentPaddingEnd;
        CharSequence text = contentViewHolder.getTvLogoName().getText();
        if (text == null) {
            text = "";
        }
        float measureText = contentViewHolder.getTvLogoName().getPaint().measureText(text.toString());
        if (COUIResponsiveUtils.isSmallScreenDp(cOUIUserStatementDialog.getContext().getResources().getConfiguration().screenWidthDp)) {
            dp = COUIStatementPanelStateChangeListener.Companion.getSCREN_DP_DEFAULT_HEIGHT();
        } else {
            dp = COUIStatementPanelStateChangeListener.Companion.getSCREN_DP_SPLIT_HEIGHT();
        }
        float value = dp.getValue();
        if (((float) panelWidth) < measureText) {
            z = true;
        } else {
            z = false;
        }
        if (((float) cOUIUserStatementDialog.getPanelHeight()) / cOUIUserStatementDialog.getContext().getResources().getDisplayMetrics().density < value) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (contentViewHolder.getTxtStatement().getMeasuredHeight() + i < contentViewHolder.getScrollText().getMaxHeight() || contentViewHolder.getScrollText().getMaxHeight() <= 0 || (COUIResponsiveUtils.isSmallScreenDp(cOUIUserStatementDialog.getContext().getResources().getConfiguration().screenWidthDp) && z && z2)) {
            COUIComponentMaxHeightScrollView scrollText2 = contentViewHolder.getScrollText();
            if (TextUtils.isEmpty(contentViewHolder.getTxtStatement().getText())) {
                i4 = 8;
            }
            scrollText2.setVisibility(i4);
            contentViewHolder.getScrollTextStatementProtocol().setVisibility(8);
        } else {
            contentViewHolder.getTxtStatement().setText(charSequence);
            contentViewHolder.getTvStatementProtocol().setText(charSequence2);
            COUIComponentMaxHeightScrollView scrollText3 = contentViewHolder.getScrollText();
            if (TextUtils.isEmpty(charSequence)) {
                i2 = 8;
            } else {
                i2 = 0;
            }
            scrollText3.setVisibility(i2);
            COUIComponentMaxHeightScrollView scrollTextStatementProtocol = contentViewHolder.getScrollTextStatementProtocol();
            if (!TextUtils.isEmpty(charSequence2)) {
                i3 = 0;
            }
            scrollTextStatementProtocol.setVisibility(i3);
        }
        if ((contentViewHolder instanceof NormalContentViewHolder) && cOUIUserStatementDialog.mEnumPanelStatusType != COUIStatementPanelStateChangeListener.PanelStatusTypeEnum.SPLIT_SCREEN && (normalContentViewHolder = cOUIUserStatementDialog.normalContentViewHolder) != null) {
            List<COUIUserStatementListItem> list = cOUIUserStatementDialog.listItems;
            View view = cOUIUserStatementDialog.customView;
            int i5 = cOUIUserStatementDialog.panelPaddingTopMin;
            int i6 = cOUIUserStatementDialog.panelStartPadding;
            int i7 = cOUIUserStatementDialog.panelEndPadding;
            Context context = cOUIUserStatementDialog.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            normalContentViewHolder.updateLogoPaddingTop(list, view, i5, i6, i7, context, cOUIUserStatementDialog.contentPaddingEnd, cOUIUserStatementDialog.mCoordinatorLayoutMinInsetsTop, cOUIUserStatementDialog.getPanelHeight(), cOUIUserStatementDialog.getPanelWidth(), z, z2);
        }
    }

    public final void initMINIView(MINIContentViewHolder mINIContentViewHolder) {
        TextView appStatement = mINIContentViewHolder.getAppStatement();
        COUIDarkModeUtil.setForceDarkAllow(appStatement, false);
        Context context = appStatement.getContext();
        int i = R$attr.couiColorSecondNeutral;
        appStatement.setTextColor(COUIContextUtil.getAttrColor(context, i));
        COUIChangeTextUtil.adaptFontSize(appStatement, 2);
        COUILinkMovementMethod cOUILinkMovementMethod = COUILinkMovementMethod.INSTANCE;
        appStatement.setMovementMethod(cOUILinkMovementMethod);
        TextView protocolStatement = mINIContentViewHolder.getProtocolStatement();
        if (protocolStatement != null) {
            COUIDarkModeUtil.setForceDarkAllow(protocolStatement, false);
            protocolStatement.setVisibility(0);
            protocolStatement.setTextColor(COUIContextUtil.getAttrColor(protocolStatement.getContext(), i));
            COUIChangeTextUtil.adaptFontSize(protocolStatement, 2);
            protocolStatement.setMovementMethod(cOUILinkMovementMethod);
        }
        COUIComponentMaxHeightScrollView mScrollViewComponent = mINIContentViewHolder.getMScrollViewComponent();
        if (mScrollViewComponent != null) {
            TextView protocolStatement2 = mINIContentViewHolder.getProtocolStatement();
            if (protocolStatement2 != null) {
                protocolStatement2.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            }
            mScrollViewComponent.setMaxHeight((mScrollViewComponent.getContext().getResources().getDimensionPixelOffset(R$dimen.coui_component_statement_max_height) - mScrollViewComponent.getMeasuredHeight()) - mScrollViewComponent.getPaddingTop());
            COUIComponentMaxHeightScrollView mScrollViewComponent2 = mINIContentViewHolder.getMScrollViewComponent();
            if (mScrollViewComponent2 != null) {
                mScrollViewComponent2.setProtocolFixed(true);
            }
        }
        TextView exitButton = mINIContentViewHolder.getExitButton();
        exitButton.setOnClickListener(new im2(this, 0));
        COUITextViewCompatUtil.setPressRippleDrawable(exitButton);
        COUIButton bottomButton = mINIContentViewHolder.getBottomButton();
        bottomButton.setOnClickListener(new jm2(this, 0));
        mINIContentViewHolder.setBottomButtonWrap(new SingleButtonWrap(bottomButton, 0));
        mINIContentViewHolder.getSmallLandexitButton().setOnClickListener(new vk2(this, 1));
        mINIContentViewHolder.getSmallLandConfirmButton().setOnClickListener(new km2(this, 0));
        mINIContentViewHolder.getTitleView().setText(this.titleText);
        mINIContentViewHolder.getBottomButton().setText(this.bottomButtonText);
        mINIContentViewHolder.getExitButton().setText(this.exitButtonText);
        mINIContentViewHolder.getAppStatement().setText(this.statement);
        mINIContentViewHolder.getProtocolStatement().setText(this.protocolText);
        mINIContentViewHolder.getSmallLandConfirmButton().setText(this.bottomButtonText);
        mINIContentViewHolder.getSmallLandexitButton().setText(this.exitButtonText);
        SimpleButtonGroupCtrl simpleButtonGroupCtrl = new SimpleButtonGroupCtrl();
        simpleButtonGroupCtrl.registerButton(mINIContentViewHolder.getSmallLandexitButton(), 3);
        simpleButtonGroupCtrl.registerButton(mINIContentViewHolder.getSmallLandConfirmButton(), 3);
        mINIContentViewHolder.setSimpleButtonGroupCtrl(simpleButtonGroupCtrl);
    }

    public static final void initMINIView$lambda$23$lambda$22(COUIUserStatementDialog cOUIUserStatementDialog, View view) {
        Intrinsics.checkNotNullParameter(cOUIUserStatementDialog, "this$0");
        OnButtonClickListener onButtonClickListener = cOUIUserStatementDialog.onButtonClickListener;
        if (onButtonClickListener != null) {
            onButtonClickListener.onExitButtonClick();
        }
    }

    public static final void initMINIView$lambda$25$lambda$24(COUIUserStatementDialog cOUIUserStatementDialog, View view) {
        Intrinsics.checkNotNullParameter(cOUIUserStatementDialog, "this$0");
        OnButtonClickListener onButtonClickListener = cOUIUserStatementDialog.onButtonClickListener;
        if (onButtonClickListener != null) {
            onButtonClickListener.onBottomButtonClick();
        }
    }

    public static final void initMINIView$lambda$27$lambda$26(COUIUserStatementDialog cOUIUserStatementDialog, View view) {
        Intrinsics.checkNotNullParameter(cOUIUserStatementDialog, "this$0");
        OnButtonClickListener onButtonClickListener = cOUIUserStatementDialog.onButtonClickListener;
        if (onButtonClickListener != null) {
            onButtonClickListener.onExitButtonClick();
        }
    }

    public static final void initMINIView$lambda$29$lambda$28(COUIUserStatementDialog cOUIUserStatementDialog, View view) {
        Intrinsics.checkNotNullParameter(cOUIUserStatementDialog, "this$0");
        OnButtonClickListener onButtonClickListener = cOUIUserStatementDialog.onButtonClickListener;
        if (onButtonClickListener != null) {
            onButtonClickListener.onBottomButtonClick();
        }
    }

    public final void initNormalView() {
        NormalContentViewHolder normalContentViewHolder = this.normalContentViewHolder;
        if (normalContentViewHolder != null) {
            initViewHolderBind(normalContentViewHolder);
        }
    }

    public final void initSmallLandView() {
        SmallLandContentViewHolder smallLandContentViewHolder = this.smallLandContentViewHolder;
        if (smallLandContentViewHolder != null) {
            initViewHolderBind(smallLandContentViewHolder);
        }
    }

    public final void initTinyView(TinyContentViewHolder tinyContentViewHolder) {
        TextView appStatementTiny = tinyContentViewHolder.getAppStatementTiny();
        COUIDarkModeUtil.setForceDarkAllow(appStatementTiny, false);
        appStatementTiny.setTextColor(COUIContextUtil.getAttrColor(appStatementTiny.getContext(), R$attr.couiColorSecondNeutral));
        COUIChangeTextUtil.adaptFontSize(appStatementTiny, 2);
        appStatementTiny.setMovementMethod(COUILinkMovementMethod.INSTANCE);
        tinyContentViewHolder.getBtnConfirmTiny().setOnClickListener(new em2(this, 0));
        tinyContentViewHolder.getBtnExitTiny().setOnClickListener(new gm2(this, 0));
        tinyContentViewHolder.getTitleTiny().setText(this.titleText);
        tinyContentViewHolder.getBtnConfirmTiny().setText(this.bottomButtonText);
        tinyContentViewHolder.getBtnExitTiny().setText(this.exitButtonText);
        tinyContentViewHolder.getAppStatementTiny().setText(this.statement);
        if (!TextUtils.isEmpty(this.protocolText)) {
            tinyContentViewHolder.getAppStatementTiny().append(this.protocolText);
        }
        View view = this.customViewTiny;
        if (view != null) {
            tinyContentViewHolder.getCustomFunctionalAreaTiny().addView(view);
        }
    }

    public static final void initTinyView$lambda$33$lambda$32(COUIUserStatementDialog cOUIUserStatementDialog, View view) {
        Intrinsics.checkNotNullParameter(cOUIUserStatementDialog, "this$0");
        OnButtonClickListener onButtonClickListener = cOUIUserStatementDialog.onButtonClickListener;
        if (onButtonClickListener != null) {
            onButtonClickListener.onBottomButtonClick();
        }
    }

    public static final void initTinyView$lambda$35$lambda$34(COUIUserStatementDialog cOUIUserStatementDialog, View view) {
        Intrinsics.checkNotNullParameter(cOUIUserStatementDialog, "this$0");
        OnButtonClickListener onButtonClickListener = cOUIUserStatementDialog.onButtonClickListener;
        if (onButtonClickListener != null) {
            onButtonClickListener.onExitButtonClick();
        }
    }

    private final void initViewHolderBind(ContentViewHolder contentViewHolder) {
        contentViewHolder.getIvLogo().setImageDrawable(this.logoDrawable);
        contentViewHolder.getTvLogoSubTitle().setText(this.titleText);
        contentViewHolder.getTvLogoName().setText(this.appName);
        contentViewHolder.getTvLogoMessage().setText(this.appMessage);
        contentViewHolder.getTxtStatement().setText(this.statement);
        if (!TextUtils.isEmpty(this.protocolText)) {
            contentViewHolder.getTxtStatement().append(this.protocolText);
        }
        TextView exitButton = contentViewHolder.getExitButton();
        if (exitButton != null) {
            exitButton.setText(this.exitButtonText);
        }
        contentViewHolder.getSmallLandExitButton().setText(this.exitButtonText);
        contentViewHolder.getSmallLandConfirmButton().setText(this.bottomButtonText);
        COUIButton btnConfirm = contentViewHolder.getBtnConfirm();
        if (btnConfirm != null) {
            btnConfirm.setText(this.bottomButtonText);
        }
        contentViewHolder.bindList(this.listViewHolderArray);
        COUIChangeTextUtil.adaptFontSize(contentViewHolder.getTvLogoMessage(), 2);
        COUIChangeTextUtil.adaptFontSize(contentViewHolder.getTvLogoSubTitle(), 2);
        COUIChangeTextUtil.adaptFontSize(contentViewHolder.getTvLogoName(), 4);
        TextView txtStatement = contentViewHolder.getTxtStatement();
        COUIChangeTextUtil.adaptFontSize(txtStatement, 2);
        COUILinkMovementMethod cOUILinkMovementMethod = COUILinkMovementMethod.INSTANCE;
        txtStatement.setMovementMethod(cOUILinkMovementMethod);
        TextView tvStatementProtocol = contentViewHolder.getTvStatementProtocol();
        COUIChangeTextUtil.adaptFontSize(tvStatementProtocol, 2);
        tvStatementProtocol.setMovementMethod(cOUILinkMovementMethod);
        TextView exitButton2 = contentViewHolder.getExitButton();
        if (exitButton2 != null) {
            exitButton2.setOnClickListener(new lm2(this, 0));
            COUITextViewCompatUtil.setPressRippleDrawable(exitButton2);
        }
        COUIButton btnConfirm2 = contentViewHolder.getBtnConfirm();
        if (btnConfirm2 != null) {
            btnConfirm2.setOnClickListener(new mm2(this, 0));
        }
        contentViewHolder.getSmallLandExitButton().setOnClickListener(new nm2(this, 0));
        contentViewHolder.getSmallLandConfirmButton().setOnClickListener(new om2(this, 0));
        if (TextUtils.isEmpty(this.protocolText)) {
            contentViewHolder.getScrollTextStatementProtocol().setVisibility(8);
        }
        contentViewHolder.bindBottomButtonWarp();
        contentViewHolder.bindSimpleButtonGroupCtrl();
    }

    public static final void initViewHolderBind$lambda$12$lambda$11(COUIUserStatementDialog cOUIUserStatementDialog, View view) {
        Intrinsics.checkNotNullParameter(cOUIUserStatementDialog, "this$0");
        OnButtonClickListener onButtonClickListener = cOUIUserStatementDialog.onButtonClickListener;
        if (onButtonClickListener != null) {
            onButtonClickListener.onExitButtonClick();
        }
    }

    public static final void initViewHolderBind$lambda$14$lambda$13(COUIUserStatementDialog cOUIUserStatementDialog, View view) {
        Intrinsics.checkNotNullParameter(cOUIUserStatementDialog, "this$0");
        OnButtonClickListener onButtonClickListener = cOUIUserStatementDialog.onButtonClickListener;
        if (onButtonClickListener != null) {
            onButtonClickListener.onBottomButtonClick();
        }
    }

    public static final void initViewHolderBind$lambda$16$lambda$15(COUIUserStatementDialog cOUIUserStatementDialog, View view) {
        Intrinsics.checkNotNullParameter(cOUIUserStatementDialog, "this$0");
        OnButtonClickListener onButtonClickListener = cOUIUserStatementDialog.onButtonClickListener;
        if (onButtonClickListener != null) {
            onButtonClickListener.onExitButtonClick();
        }
    }

    public static final void initViewHolderBind$lambda$18$lambda$17(COUIUserStatementDialog cOUIUserStatementDialog, View view) {
        Intrinsics.checkNotNullParameter(cOUIUserStatementDialog, "this$0");
        OnButtonClickListener onButtonClickListener = cOUIUserStatementDialog.onButtonClickListener;
        if (onButtonClickListener != null) {
            onButtonClickListener.onBottomButtonClick();
        }
    }

    public final CharSequence getAppMessage() {
        return this.appMessage;
    }

    public final CharSequence getAppName() {
        return this.appName;
    }

    public final CharSequence getBottomButtonText() {
        return this.bottomButtonText;
    }

    public final View getCustomView() {
        return this.customView;
    }

    public final View getCustomViewTiny() {
        return this.customViewTiny;
    }

    public final CharSequence getExitButtonText() {
        return this.exitButtonText;
    }

    public final OnItemClickListener getItemClickListener() {
        return this.itemClickListener;
    }

    public final List<COUIUserStatementListItem> getListItems() {
        return this.listItems;
    }

    public final Drawable getLogoDrawable() {
        return this.logoDrawable;
    }

    public final OnButtonClickListener getOnButtonClickListener() {
        return this.onButtonClickListener;
    }

    public final CharSequence getProtocolText() {
        return this.protocolText;
    }

    public final CharSequence getStatement() {
        return this.statement;
    }

    public final CharSequence getTitleText() {
        return this.titleText;
    }

    public final void setAppMessage(CharSequence charSequence) {
        this.appMessage = charSequence;
    }

    public final void setAppName(CharSequence charSequence) {
        this.appName = charSequence;
    }

    public final void setBottomButtonText(CharSequence charSequence) {
        this.bottomButtonText = charSequence;
    }

    public final void setCustomView(View view) {
        this.customView = view;
    }

    public final void setCustomViewTiny(View view) {
        this.customViewTiny = view;
    }

    public final void setExitButtonText(CharSequence charSequence) {
        this.exitButtonText = charSequence;
    }

    @Override // com.coui.appcompat.panel.COUIBottomSheetDialog
    @Deprecated
    public void setIsShowInMaxHeight(boolean z) {
        super.setIsShowInMaxHeight(z);
        this.isFullPage = z;
    }

    public final void setItemClickListener(OnItemClickListener onItemClickListener) {
        this.itemClickListener = onItemClickListener;
    }

    public final void setListItems(List<COUIUserStatementListItem> list) {
        this.listItems = list;
        this.listViewHolderArray.clear();
        List<COUIUserStatementListItem> list2 = this.listItems;
        if (list2 != null) {
            Intrinsics.checkNotNull(list2);
            int size = list2.size();
            for (int i = 0; i < size; i++) {
                List<COUIUserStatementListItem> list3 = this.listItems;
                Intrinsics.checkNotNull(list3);
                COUIUserStatementListItem cOUIUserStatementListItem = list3.get(i);
                ConstraintLayout constraintLayout = (ConstraintLayout) LayoutInflater.from(getContext()).inflate(R$layout.coui_component_statement_list_item, (ViewGroup) null);
                if (constraintLayout != null) {
                    ListItemViewHolder listItemViewHolder = new ListItemViewHolder(this, constraintLayout);
                    TextView title = listItemViewHolder.getTitle();
                    if (title != null) {
                        COUIChangeTextUtil.adaptFontSize(title, 2);
                    }
                    TextView message = listItemViewHolder.getMessage();
                    if (message != null) {
                        COUIChangeTextUtil.adaptFontSize(message, 2);
                    }
                    listItemViewHolder.bindListener(this.itemClickListener);
                    listItemViewHolder.bindItemData(cOUIUserStatementListItem, i);
                    this.listViewHolderArray.add(listItemViewHolder);
                }
            }
        }
    }

    public final void setLogoDrawable(Drawable drawable) {
        this.logoDrawable = drawable;
    }

    public final void setOnButtonClickListener(OnButtonClickListener onButtonClickListener) {
        this.onButtonClickListener = onButtonClickListener;
    }

    public final void setProtocolText(CharSequence charSequence) {
        this.protocolText = charSequence;
    }

    public final void setStatement(CharSequence charSequence) {
        this.statement = charSequence;
    }

    public final void setTitleText(CharSequence charSequence) {
        this.titleText = charSequence;
    }

    @Override // com.coui.appcompat.panel.COUIBottomSheetDialog, android.app.Dialog
    public void show() {
        if (COUIResponsiveUtils.isSmallScreenDp(getContext().getResources().getConfiguration().screenWidthDp) && ((float) getContext().getResources().getConfiguration().screenWidthDp) < COUIStatementPanelStateChangeListener.Companion.getSCREN_DP_MINI_WIDTH().getValue()) {
            setIsInTinyScreen(true, false);
            super.setIsShowInMaxHeight(true);
        }
        super.show();
        Configuration configuration = getContext().getResources().getConfiguration();
        Intrinsics.checkNotNullExpressionValue(configuration, "context.resources.configuration");
        checkPanelStatus(configuration);
    }

    @Override // com.coui.appcompat.panel.COUIBottomSheetDialog
    public void updateLayoutWhileConfigChange(Configuration configuration) {
        int i;
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        super.updateLayoutWhileConfigChange(configuration);
        if (getContext().getResources().getConfiguration().screenWidthDp == configuration.screenWidthDp && getContext().getResources().getConfiguration().screenHeightDp == (i = configuration.screenHeightDp)) {
            int i2 = configuration.screenWidthDp;
            if (i2 != this.oldScreenWidthDp || i != this.oldScreenHeightDp) {
                this.oldScreenWidthDp = i2;
                this.oldScreenHeightDp = i;
                checkPanelStatus(configuration);
            }
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public COUIUserStatementDialog(Context context, int i) {
        this(context, i, 0.0f, 0.0f, 12, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void setBottomButtonText(int i) {
        this.bottomButtonText = getContext().getString(i);
    }

    public final void setExitButtonText(int i) {
        this.exitButtonText = getContext().getString(i);
    }

    public final void setProtocolText(int i) {
        this.protocolText = getContext().getString(i);
    }

    public final void setStatement(int i) {
        this.statement = getContext().getString(i);
    }

    public final void setTitleText(int i) {
        this.titleText = getContext().getString(i);
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public COUIUserStatementDialog(Context context, int i, float f) {
        this(context, i, f, 0.0f, 8, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ COUIUserStatementDialog(Context context, int i, float f, float f2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? R$style.DefaultBottomSheetDialog : i, (i2 & 4) != 0 ? Float.MIN_VALUE : f, (i2 & 8) != 0 ? Float.MIN_VALUE : f2);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public COUIUserStatementDialog(Context context, int i, float f, float f2) {
        super(context, i, f, f2);
        Intrinsics.checkNotNullParameter(context, "context");
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R$dimen.coui_component_statement_margin_top_min);
        this.panelPaddingTopMin = dimensionPixelSize;
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R$dimen.coui_component_statement_expand_scroll_padding);
        this.expandScrollPadding = dimensionPixelSize2;
        this.expandPanelMarginTop = dimensionPixelSize - dimensionPixelSize2;
        this.scrollTextMaxHeightNormal = context.getResources().getDimensionPixelSize(R$dimen.coui_component_statement_scroll_text_height_normal);
        this.scrollTextMaxHeight = context.getResources().getDimensionPixelSize(R$dimen.coui_component_statement_scroll_text_height_max);
        this.panelStartPadding = context.getResources().getDimensionPixelSize(R$dimen.coui_component_statement_panel_start_padding);
        this.panelEndPadding = context.getResources().getDimensionPixelSize(R$dimen.coui_component_statement_panel_end_padding);
        this.customPaddingTop = context.getResources().getDimensionPixelSize(R$dimen.coui_component_statement_custom_padding_top);
        this.messagePaddingTop = context.getResources().getDimensionPixelSize(R$dimen.coui_component_statement_logo_message_margin_top);
        this.subTitlePaddingTop = context.getResources().getDimensionPixelSize(R$dimen.coui_component_statement_logo_subtitle_margin);
        this.contentPaddingEnd = context.getResources().getDimensionPixelOffset(R$dimen.coui_component_statement_panel_content_item_end_padding);
        this.customLayoutMinHeight = context.getResources().getDimensionPixelOffset(R$dimen.coui_component_statement_custom_layout_min_height);
        this.isFullPage = true;
        this.listViewHolderArray = new ArrayList();
        this.mEnumPanelStatusType = COUIStatementPanelStateChangeListener.PanelStatusTypeEnum.INIT;
        this.changeEnumUIListener = new COUIStatementPanelStateChangeListener(this, context) { // from class: com.coui.appcompat.statement.COUIUserStatementDialog$changeEnumUIListener$1
            final /* synthetic */ Context $context;
            final /* synthetic */ COUIUserStatementDialog this$0;

            {
                this.this$0 = r1;
                this.$context = r2;
            }

            @Override // com.coui.appcompat.statement.COUIStatementPanelStateChangeListener
            public void initMINIContentView(Configuration configuration, COUIStatementPanelStateChangeListener.PanelStatusTypeEnum panelStatusTypeEnum) {
                Intrinsics.checkNotNullParameter(configuration, "configuration");
                Intrinsics.checkNotNullParameter(panelStatusTypeEnum, "oldPanelStatusTypeEnum");
                if (panelStatusTypeEnum != COUIStatementPanelStateChangeListener.PanelStatusTypeEnum.MINI) {
                    if (this.this$0.miniContentViewHolder == null) {
                        this.this$0.miniContentView = LayoutInflater.from(this.$context).inflate(R$layout.coui_component_statement_with_protocol_fixed, (ViewGroup) null);
                        View view = this.this$0.miniContentView;
                        if (view != null) {
                            this.this$0.miniContentViewHolder = new COUIUserStatementDialog.MINIContentViewHolder(view);
                        }
                        COUIUserStatementDialog.MINIContentViewHolder mINIContentViewHolder = this.this$0.miniContentViewHolder;
                        if (mINIContentViewHolder != null) {
                            this.this$0.initMINIView(mINIContentViewHolder);
                        }
                    }
                    COUIUserStatementDialog cOUIUserStatementDialog = this.this$0;
                    cOUIUserStatementDialog.setContentView(cOUIUserStatementDialog.miniContentView);
                    this.this$0.getBehavior().setDraggable(false);
                    ViewParent parent = this.this$0.getDragableLinearLayout().getDragView().getParent();
                    Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
                    ((View) parent).setVisibility(8);
                }
            }

            @Override // com.coui.appcompat.statement.COUIStatementPanelStateChangeListener
            public void initNormalContentView(Configuration configuration, COUIStatementPanelStateChangeListener.PanelStatusTypeEnum panelStatusTypeEnum) {
                Intrinsics.checkNotNullParameter(configuration, "configuration");
                Intrinsics.checkNotNullParameter(panelStatusTypeEnum, "oldPanelStatusTypeEnum");
                if (panelStatusTypeEnum != COUIStatementPanelStateChangeListener.PanelStatusTypeEnum.NORMAL) {
                    if (this.this$0.normalContentViewHolder == null) {
                        this.this$0.normalContentView = LayoutInflater.from(this.$context).inflate(R$layout.coui_component_full_page_statement_with_protocol, (ViewGroup) null);
                        View view = this.this$0.normalContentView;
                        if (view != null) {
                            COUIUserStatementDialog cOUIUserStatementDialog = this.this$0;
                            cOUIUserStatementDialog.normalContentViewHolder = new COUIUserStatementDialog.NormalContentViewHolder(view, this.$context);
                            cOUIUserStatementDialog.initNormalView();
                        }
                    }
                    COUIUserStatementDialog.NormalContentViewHolder normalContentViewHolder = this.this$0.normalContentViewHolder;
                    if (normalContentViewHolder != null) {
                        normalContentViewHolder.bindList(this.this$0.listViewHolderArray);
                    }
                    COUIUserStatementDialog.NormalContentViewHolder normalContentViewHolder2 = this.this$0.normalContentViewHolder;
                    if (normalContentViewHolder2 != null) {
                        normalContentViewHolder2.bindCustomView(this.this$0.getCustomView());
                    }
                    COUIUserStatementDialog cOUIUserStatementDialog2 = this.this$0;
                    cOUIUserStatementDialog2.setContentView(cOUIUserStatementDialog2.normalContentView);
                    this.this$0.getBehavior().setDraggable(false);
                    ViewParent parent = this.this$0.getDragableLinearLayout().getDragView().getParent();
                    Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
                    ((View) parent).setVisibility(8);
                }
            }

            @Override // com.coui.appcompat.statement.COUIStatementPanelStateChangeListener
            public void initSmallLandContentView(Configuration configuration, COUIStatementPanelStateChangeListener.PanelStatusTypeEnum panelStatusTypeEnum) {
                Intrinsics.checkNotNullParameter(configuration, "configuration");
                Intrinsics.checkNotNullParameter(panelStatusTypeEnum, "oldPanelStatusTypeEnum");
                if (panelStatusTypeEnum != COUIStatementPanelStateChangeListener.PanelStatusTypeEnum.SMALL_LAND) {
                    if (this.this$0.smallLandContentViewHolder == null) {
                        this.this$0.smallLandContentView = LayoutInflater.from(this.$context).inflate(R$layout.coui_component_full_page_statement_with_protocol_small_land, (ViewGroup) null);
                        View view = this.this$0.smallLandContentView;
                        if (view != null) {
                            COUIUserStatementDialog cOUIUserStatementDialog = this.this$0;
                            cOUIUserStatementDialog.smallLandContentViewHolder = new COUIUserStatementDialog.SmallLandContentViewHolder(view, this.$context);
                            cOUIUserStatementDialog.initSmallLandView();
                        }
                    }
                    COUIUserStatementDialog.SmallLandContentViewHolder smallLandContentViewHolder = this.this$0.smallLandContentViewHolder;
                    if (smallLandContentViewHolder != null) {
                        smallLandContentViewHolder.bindList(this.this$0.listViewHolderArray);
                    }
                    COUIUserStatementDialog.SmallLandContentViewHolder smallLandContentViewHolder2 = this.this$0.smallLandContentViewHolder;
                    if (smallLandContentViewHolder2 != null) {
                        smallLandContentViewHolder2.bindCustomView(this.this$0.getCustomView());
                    }
                    COUIUserStatementDialog cOUIUserStatementDialog2 = this.this$0;
                    cOUIUserStatementDialog2.setContentView(cOUIUserStatementDialog2.smallLandContentView);
                    this.this$0.getBehavior().setDraggable(false);
                    ViewParent parent = this.this$0.getDragableLinearLayout().getDragView().getParent();
                    Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
                    ((View) parent).setVisibility(8);
                }
            }

            @Override // com.coui.appcompat.statement.COUIStatementPanelStateChangeListener
            public void initSplitScreenContentView(Configuration configuration, COUIStatementPanelStateChangeListener.PanelStatusTypeEnum panelStatusTypeEnum) {
                Intrinsics.checkNotNullParameter(configuration, "configuration");
                Intrinsics.checkNotNullParameter(panelStatusTypeEnum, "oldPanelStatusTypeEnum");
                initNormalContentView(configuration, panelStatusTypeEnum);
            }

            @Override // com.coui.appcompat.statement.COUIStatementPanelStateChangeListener
            public void initTinyContentView(Configuration configuration, COUIStatementPanelStateChangeListener.PanelStatusTypeEnum panelStatusTypeEnum) {
                Intrinsics.checkNotNullParameter(configuration, "configuration");
                Intrinsics.checkNotNullParameter(panelStatusTypeEnum, "oldPanelStatusTypeEnum");
                if (panelStatusTypeEnum != COUIStatementPanelStateChangeListener.PanelStatusTypeEnum.TINY) {
                    if (this.this$0.tinyContentViewHolder == null) {
                        this.this$0.tinyContentView = LayoutInflater.from(this.$context).inflate(R$layout.coui_component_statement_with_protocol_fixed_tiny, (ViewGroup) null);
                        View view = this.this$0.tinyContentView;
                        if (view != null) {
                            this.this$0.tinyContentViewHolder = new COUIUserStatementDialog.TinyContentViewHolder(view);
                        }
                        COUIUserStatementDialog.TinyContentViewHolder tinyContentViewHolder = this.this$0.tinyContentViewHolder;
                        if (tinyContentViewHolder != null) {
                            this.this$0.initTinyView(tinyContentViewHolder);
                        }
                    }
                    COUIUserStatementDialog cOUIUserStatementDialog = this.this$0;
                    cOUIUserStatementDialog.setContentView(cOUIUserStatementDialog.tinyContentView);
                    this.this$0.getBehavior().setDraggable(false);
                    COUIPanelBarView panelBarView = this.this$0.getDragableLinearLayout().getPanelBarView();
                    if (panelBarView != null) {
                        panelBarView.setVisibility(8);
                    }
                    this.this$0.getDragableLinearLayout().getDragView().setVisibility(8);
                }
            }

            @Override // com.coui.appcompat.statement.COUIStatementPanelStateChangeListener
            public void updateMINIContentView(Configuration configuration) {
                Intrinsics.checkNotNullParameter(configuration, "configuration");
                COUIUserStatementDialog.MINIContentViewHolder mINIContentViewHolder = this.this$0.miniContentViewHolder;
                if (mINIContentViewHolder != null) {
                    Context context2 = this.this$0.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext()");
                    mINIContentViewHolder.refreshMINITextSize(configuration, context2);
                }
                COUIUserStatementDialog.MINIContentViewHolder mINIContentViewHolder2 = this.this$0.miniContentViewHolder;
                if (mINIContentViewHolder2 != null) {
                    Context context3 = this.this$0.getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "getContext()");
                    mINIContentViewHolder2.refreshSimpleButtonGroupCtrl(configuration, context3);
                }
            }

            @Override // com.coui.appcompat.statement.COUIStatementPanelStateChangeListener
            public void updateNormalContentView(Configuration configuration) {
                Intrinsics.checkNotNullParameter(configuration, "configuration");
                COUIUserStatementDialog.NormalContentViewHolder normalContentViewHolder = this.this$0.normalContentViewHolder;
                if (normalContentViewHolder != null) {
                    COUIUserStatementDialog cOUIUserStatementDialog = this.this$0;
                    cOUIUserStatementDialog.addOnLayoutChangeListenerToScrollText(cOUIUserStatementDialog.getStatement(), cOUIUserStatementDialog.getProtocolText(), normalContentViewHolder);
                }
                COUIUserStatementDialog.NormalContentViewHolder normalContentViewHolder2 = this.this$0.normalContentViewHolder;
                if (normalContentViewHolder2 != null) {
                    normalContentViewHolder2.updateNormalFoldingScrollUI();
                }
                COUIUserStatementDialog.NormalContentViewHolder normalContentViewHolder3 = this.this$0.normalContentViewHolder;
                if (normalContentViewHolder3 != null) {
                    normalContentViewHolder3.updateScrollTextMaxHeight(this.this$0.getListItems(), this.this$0.getCustomView(), configuration, this.this$0.scrollTextMaxHeightNormal, this.this$0.scrollTextMaxHeight, this.$context);
                }
                COUIUserStatementDialog.NormalContentViewHolder normalContentViewHolder4 = this.this$0.normalContentViewHolder;
                if (normalContentViewHolder4 != null) {
                    normalContentViewHolder4.updateLayoutUiVisibleState(this.this$0.getListItems(), this.this$0.getCustomView(), this.this$0.messagePaddingTop, this.this$0.customPaddingTop, this.this$0.subTitlePaddingTop);
                }
                COUIUserStatementDialog.NormalContentViewHolder normalContentViewHolder5 = this.this$0.normalContentViewHolder;
                if (normalContentViewHolder5 != null) {
                    View contentView = this.this$0.getContentView();
                    Intrinsics.checkNotNullExpressionValue(contentView, "contentView");
                    normalContentViewHolder5.refreshBottomButtonWarp(configuration, contentView);
                }
                COUIUserStatementDialog.NormalContentViewHolder normalContentViewHolder6 = this.this$0.normalContentViewHolder;
                if (normalContentViewHolder6 != null) {
                    View contentView2 = this.this$0.getContentView();
                    Intrinsics.checkNotNullExpressionValue(contentView2, "contentView");
                    normalContentViewHolder6.refreshSimpleButtonGroupCtrl(configuration, contentView2);
                }
            }

            @Override // com.coui.appcompat.statement.COUIStatementPanelStateChangeListener
            public void updateSmallLandContentView(Configuration configuration) {
                Intrinsics.checkNotNullParameter(configuration, "configuration");
                COUIUserStatementDialog.SmallLandContentViewHolder smallLandContentViewHolder = this.this$0.smallLandContentViewHolder;
                if (smallLandContentViewHolder != null) {
                    COUIUserStatementDialog cOUIUserStatementDialog = this.this$0;
                    cOUIUserStatementDialog.addOnLayoutChangeListenerToScrollText(cOUIUserStatementDialog.getStatement(), cOUIUserStatementDialog.getProtocolText(), smallLandContentViewHolder);
                }
                COUIUserStatementDialog.SmallLandContentViewHolder smallLandContentViewHolder2 = this.this$0.smallLandContentViewHolder;
                if (smallLandContentViewHolder2 != null) {
                    smallLandContentViewHolder2.updateLayoutUiVisibleState(this.this$0.getListItems(), this.this$0.getCustomView(), this.this$0.messagePaddingTop, this.this$0.customPaddingTop, this.this$0.subTitlePaddingTop);
                }
            }

            @Override // com.coui.appcompat.statement.COUIStatementPanelStateChangeListener
            public void updateSplitScreenContentView(Configuration configuration) {
                Intrinsics.checkNotNullParameter(configuration, "configuration");
                COUIUserStatementDialog.NormalContentViewHolder normalContentViewHolder = this.this$0.normalContentViewHolder;
                if (normalContentViewHolder != null) {
                    COUIUserStatementDialog cOUIUserStatementDialog = this.this$0;
                    cOUIUserStatementDialog.addOnLayoutChangeListenerToScrollText(cOUIUserStatementDialog.getStatement(), cOUIUserStatementDialog.getProtocolText(), normalContentViewHolder);
                }
                COUIUserStatementDialog.NormalContentViewHolder normalContentViewHolder2 = this.this$0.normalContentViewHolder;
                if (normalContentViewHolder2 != null) {
                    normalContentViewHolder2.updateExpandScrollUI(this.this$0.customLayoutMinHeight);
                }
                COUIUserStatementDialog.NormalContentViewHolder normalContentViewHolder3 = this.this$0.normalContentViewHolder;
                if (normalContentViewHolder3 != null) {
                    normalContentViewHolder3.updateSplitScreenScrollTextMaxHeight();
                }
                COUIUserStatementDialog.NormalContentViewHolder normalContentViewHolder4 = this.this$0.normalContentViewHolder;
                if (normalContentViewHolder4 != null) {
                    normalContentViewHolder4.updateLayoutUiVisibleState(this.this$0.getListItems(), this.this$0.getCustomView(), this.this$0.messagePaddingTop, this.this$0.customPaddingTop, this.this$0.subTitlePaddingTop);
                }
                COUIUserStatementDialog.NormalContentViewHolder normalContentViewHolder5 = this.this$0.normalContentViewHolder;
                if (normalContentViewHolder5 != null) {
                    View contentView = this.this$0.getContentView();
                    Intrinsics.checkNotNullExpressionValue(contentView, "contentView");
                    normalContentViewHolder5.refreshBottomButtonWarp(configuration, contentView);
                }
                COUIUserStatementDialog.NormalContentViewHolder normalContentViewHolder6 = this.this$0.normalContentViewHolder;
                if (normalContentViewHolder6 != null) {
                    View contentView2 = this.this$0.getContentView();
                    Intrinsics.checkNotNullExpressionValue(contentView2, "contentView");
                    normalContentViewHolder6.refreshSimpleButtonGroupCtrl(configuration, contentView2);
                }
                COUIUserStatementDialog.NormalContentViewHolder normalContentViewHolder7 = this.this$0.normalContentViewHolder;
                if (normalContentViewHolder7 != null) {
                    normalContentViewHolder7.updateSplitScreenLogoPaddingTop(this.this$0.expandPanelMarginTop, this.this$0.expandScrollPadding, this.this$0.expandScrollPadding, this.this$0.panelStartPadding, this.this$0.panelEndPadding, this.this$0.contentPaddingEnd);
                }
            }

            @Override // com.coui.appcompat.statement.COUIStatementPanelStateChangeListener
            public void updateTinyContentView(Configuration configuration) {
                Intrinsics.checkNotNullParameter(configuration, "configuration");
                COUIUserStatementDialog.TinyContentViewHolder tinyContentViewHolder = this.this$0.tinyContentViewHolder;
                if (tinyContentViewHolder != null) {
                    tinyContentViewHolder.refreshTinyContentViewHolder(this.this$0.getCustomViewTiny());
                }
            }
        };
        setIsShowInMaxHeight(true);
        setCanceledOnTouchOutside(false);
        this.isLargeScreenLimitMaxSize = true;
    }
}
