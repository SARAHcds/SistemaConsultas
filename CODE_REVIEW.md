# Code Review — SistemaConsultas

## Objective

This document presents a technical analysis of the
SistemaConsultas project, focusing on identifying bugs,
code improvements, validations, and business rules.

---

##  Bugs

### BUG-001 — Possible NullPointerException in ConsultaService

In the `salvar()` method, the application uses:

`consulta.getDataConsulta().getDayOfWeek()`

without checking whether `dataConsulta` was provided.

If the value is `null`, this may result in a
`NullPointerException`.

### Suggestion

Validate the date before accessing its methods.

---

##  Logic Issues

### BUG-002 — Rescheduling does not apply the same validations

The `alterarConsulta()` method allows the appointment date
and time to be changed without applying the same rules used
in the `salvar()` method.

This may allow appointments to be scheduled on weekends,
outside the clinic's business hours, or at an already occupied
time slot.

---

##  Improvements

### IMP-001 — Unused MedicoRepository

The `MedicoRepository` is declared in `ConsultaService`,
but it is not currently being used.

It is recommended to remove this dependency if it is not
required.

---

## Conclusion

The project has a functional initial structure, but there are
opportunities for improvement regarding data validation,
exception handling, business rules, and overall code
organization.
