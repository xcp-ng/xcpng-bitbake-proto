inherit xcp-ng-rpm

SRCREV = "376d5401797e52cad8d8b7b93ab9f14b92c7935c"
RPM_BRANCH = "XCPNG-4181/master"

EXTRA_UPSTREAM_RDEPENDS:append:x86-64-v2 = " \
  ${ALMA_EPEL_MIRROR}/10.1/x86_64_v2/Packages/nbd-3.27.0-1.el10_1.alma_altarch.x86_64_v2.rpm \
  "
