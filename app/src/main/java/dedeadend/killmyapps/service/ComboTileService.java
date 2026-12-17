package dedeadend.killmyapps.service;

import dedeadend.killmyapps.R;
import dedeadend.killmyapps.util.QuickActionsHelper;

public class ComboTileService extends BaseTileService {
    @Override
    protected int getAction() {
        return QuickActionsHelper.ACTION_COMBO;
    }

    @Override
    protected String getIdleLabel() {
        return getString(R.string.shortcut_combo_short);
    }

    @Override
    protected String getWorkingLabel() {
        return QuickActionsHelper.statusKilling();
    }
}
