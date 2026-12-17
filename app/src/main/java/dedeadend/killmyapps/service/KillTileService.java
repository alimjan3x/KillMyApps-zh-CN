package dedeadend.killmyapps.service;

import dedeadend.killmyapps.R;
import dedeadend.killmyapps.util.QuickActionsHelper;

public class KillTileService extends BaseTileService {

    @Override
    protected int getAction() {
        return QuickActionsHelper.ACTION_KILL;
    }

    @Override
    protected String getIdleLabel() {
        return getString(R.string.shortcut_kill_long);
    }

    @Override
    protected String getWorkingLabel() {
        return QuickActionsHelper.statusKilling();
    }
}
