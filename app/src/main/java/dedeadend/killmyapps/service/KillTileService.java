package dedeadend.killmyapps.service;

import dedeadend.killmyapps.util.QuickActionsHelper;

public class KillTileService extends BaseTileService {

    @Override
    protected int getAction() {
        return QuickActionsHelper.ACTION_KILL;
    }

    @Override
    protected String getIdleLabel() {
        return "清理应用";
    }

    @Override
    protected String getWorkingLabel() {
        return QuickActionsHelper.STATUS_KILLING;
    }
}
