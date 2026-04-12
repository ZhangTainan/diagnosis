const routes = [
  {
    path: "/login",
    name: "login",
    component: () => import("@/views/Login.vue"),
  },
  {
    path: "/register",
    name: "register",
    component: () => import("@/views/Register.vue"),
  },
  {
    path: "/",
    name: "home",
    component: () => import("@/views/Home.vue"),
    children: [
      {
        path: "admin/user",
        component: () => import("@/views/admin/User.vue"),
      },
      {
        path: "admin/patient",
        component: () => import("@/views/admin/Patient.vue"),
      },
      {
        path: "admin/doctor",
        component: () => import("@/views/admin/Doctor.vue"),
      },
      {
        path: "admin/department",
        component: () => import("@/views/admin/Department.vue"),
      },
      {
        path: "admin/medicine",
        component: () => import("@/views/admin/Medicine.vue"),
      },
      {
        path: "admin/schedule",
        component: () => import("@/views/admin/Schedule.vue"),
      },
      {
        path: "admin/appointment",
        component: () => import("@/views/admin/Appointment.vue"),
      },
      {
        path: "patient/info",
        component: () => import("@/views/patient/Info.vue"),
      },
      {
        path: "patient/appointment",
        component: () => import("@/views/patient/Appointment.vue"),
      },
      {
        path: "patient/aidiagnosis",
        component: () => import("@/views/patient/AIDiagnosis.vue"),
      },
      {
        path: "doctor/info",
        component: () => import("@/views/doctor/Info.vue"),
      },
      {
        path: "doctor/schedule",
        component: () => import("@/views/doctor/Schedule.vue"),
      },
      {
        path: "doctor/appointment",
        component: () => import("@/views/doctor/Appointment.vue"),
      },
      {
        path: "doctor/medicine",
        component: () => import("@/views/doctor/Medicine.vue"),
      },

    ],
  },
];

export default routes;
