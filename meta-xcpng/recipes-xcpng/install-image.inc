# FIXME we use this for XCPNGDEV
inherit rpm-depends

SRC_URI = "git://github.com/xcp-ng/create-install-image;protocol=https;nobranch=1"
# https://github.com/xcp-ng/create-install-image/pull/40
SRCREV = "0e3d49606f703ca78292f68694d3d58c79ce5d5a"
RPM_BRANCH = "XCPNG-3614"
