package com.coui.appcompat.statement;

import android.content.res.Configuration;
import com.coui.component.responsiveui.unit.Dp;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: COUIStatementPanelStateChangeListener.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b`\u0018\u0000 \u00112\u00020\u0001:\u0002\u0011\u0012J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0018\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0018\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0013"}, d2 = {"Lcom/coui/appcompat/statement/COUIStatementPanelStateChangeListener;", "", "initMINIContentView", "", "configuration", "Landroid/content/res/Configuration;", "oldPanelStatusTypeEnum", "Lcom/coui/appcompat/statement/COUIStatementPanelStateChangeListener$PanelStatusTypeEnum;", "initNormalContentView", "initSmallLandContentView", "initSplitScreenContentView", "initTinyContentView", "updateMINIContentView", "updateNormalContentView", "updateSmallLandContentView", "updateSplitScreenContentView", "updateTinyContentView", "Companion", "PanelStatusTypeEnum", "coui-support-statement_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface COUIStatementPanelStateChangeListener {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: COUIStatementPanelStateChangeListener.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006R\u0011\u0010\t\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0006R\u0011\u0010\u000b\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0006¨\u0006\r"}, d2 = {"Lcom/coui/appcompat/statement/COUIStatementPanelStateChangeListener$Companion;", "", "()V", "SCREN_DP_DEFAULT_HEIGHT", "Lcom/coui/component/responsiveui/unit/Dp;", "getSCREN_DP_DEFAULT_HEIGHT", "()Lcom/coui/component/responsiveui/unit/Dp;", "SCREN_DP_MINI_WIDTH", "getSCREN_DP_MINI_WIDTH", "SCREN_DP_SMALL_LAND_SINGLE_LINE_HEIGHT", "getSCREN_DP_SMALL_LAND_SINGLE_LINE_HEIGHT", "SCREN_DP_SPLIT_HEIGHT", "getSCREN_DP_SPLIT_HEIGHT", "coui-support-statement_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCOUIStatementPanelStateChangeListener.kt\nKotlin\n*S Kotlin\n*F\n+ 1 COUIStatementPanelStateChangeListener.kt\ncom/coui/appcompat/statement/COUIStatementPanelStateChangeListener$Companion\n+ 2 Dp.kt\ncom/coui/component/responsiveui/unit/DpKt\n*L\n1#1,99:1\n57#2:100\n57#2:101\n57#2:102\n57#2:103\n*S KotlinDebug\n*F\n+ 1 COUIStatementPanelStateChangeListener.kt\ncom/coui/appcompat/statement/COUIStatementPanelStateChangeListener$Companion\n*L\n31#1:100\n34#1:101\n36#1:102\n39#1:103\n*E\n"})
    /* loaded from: classes5.dex */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final Dp SCREN_DP_MINI_WIDTH = new Dp((float) 207);
        private static final Dp SCREN_DP_SPLIT_HEIGHT = new Dp((float) 600);
        private static final Dp SCREN_DP_DEFAULT_HEIGHT = new Dp((float) 670);
        private static final Dp SCREN_DP_SMALL_LAND_SINGLE_LINE_HEIGHT = new Dp((float) 300);

        private Companion() {
        }

        public final Dp getSCREN_DP_DEFAULT_HEIGHT() {
            return SCREN_DP_DEFAULT_HEIGHT;
        }

        public final Dp getSCREN_DP_MINI_WIDTH() {
            return SCREN_DP_MINI_WIDTH;
        }

        public final Dp getSCREN_DP_SMALL_LAND_SINGLE_LINE_HEIGHT() {
            return SCREN_DP_SMALL_LAND_SINGLE_LINE_HEIGHT;
        }

        public final Dp getSCREN_DP_SPLIT_HEIGHT() {
            return SCREN_DP_SPLIT_HEIGHT;
        }
    }

    /* compiled from: COUIStatementPanelStateChangeListener.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/coui/appcompat/statement/COUIStatementPanelStateChangeListener$PanelStatusTypeEnum;", "", "(Ljava/lang/String;I)V", "INIT", "NORMAL", "SMALL_LAND", "SPLIT_SCREEN", "MINI", "TINY", "coui-support-statement_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public enum PanelStatusTypeEnum {
        INIT,
        NORMAL,
        SMALL_LAND,
        SPLIT_SCREEN,
        MINI,
        TINY
    }

    void initMINIContentView(Configuration configuration, PanelStatusTypeEnum panelStatusTypeEnum);

    void initNormalContentView(Configuration configuration, PanelStatusTypeEnum panelStatusTypeEnum);

    void initSmallLandContentView(Configuration configuration, PanelStatusTypeEnum panelStatusTypeEnum);

    void initSplitScreenContentView(Configuration configuration, PanelStatusTypeEnum panelStatusTypeEnum);

    void initTinyContentView(Configuration configuration, PanelStatusTypeEnum panelStatusTypeEnum);

    void updateMINIContentView(Configuration configuration);

    void updateNormalContentView(Configuration configuration);

    void updateSmallLandContentView(Configuration configuration);

    void updateSplitScreenContentView(Configuration configuration);

    void updateTinyContentView(Configuration configuration);
}
