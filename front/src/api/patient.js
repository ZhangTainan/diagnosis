import axios from "./axios-instance";

export function list(page, size, keyword) {
  return axios.get("/patient/list", {
    params: {
      page,
      size,
      keyword,
    },
  });
}

export function get(id, number) {
  return axios.get("/patient/get", {
    params: {
      id,
      number,
    },
  });
}

export function add(data) {
  return axios.post("/patient/add", data, {
    headers: {
      "Content-Type": "application/json",
    },
  });
}

export function update(data) {
  return axios.patch("/patient/update", data, {
    headers: {
      "Content-Type": "application/json",
    },
  });
}

export function del(id) {
  return axios.delete("/patient/delete", null, {
    params: {
      id,
    },
  });
}

export function getByPhone(phone) {
  return axios.get("/patient/getByPhone", {
    params: {
      phone
    }
  })
}

export function registration({ patientId, scheduleId }) {
  return axios.post("/patient/registration", {
    patientId,
    scheduleId
  }, {
    headers: {
      "Content-Type": "application/json",
    },
  });

}

export function cancelRegistration(appointmentId) {
  return axios.patch("/patient/cancelRegistration", null, {
    params: {
      appointmentId
    }
  });
}