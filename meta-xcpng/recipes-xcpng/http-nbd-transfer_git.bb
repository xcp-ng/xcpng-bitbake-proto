inherit xcp-ng-rpm

# https://github.com/xcp-ng-rpms/http-nbd-transfer/pull/11
SRCREV = "da9d7ec1d216d40bbfb718a331b1c27baa8e20d4"
RPM_BRANCH = "XCPNG-4181/master"

EXTRA_UPSTREAM_RDEPENDS:append:x86-64-v2 = " \
  ${ALMA_EPEL_MIRROR}/10.1/x86_64_v2/Packages/nbd-3.27.0-1.el10_1.alma_altarch.x86_64_v2.rpm \
  "
