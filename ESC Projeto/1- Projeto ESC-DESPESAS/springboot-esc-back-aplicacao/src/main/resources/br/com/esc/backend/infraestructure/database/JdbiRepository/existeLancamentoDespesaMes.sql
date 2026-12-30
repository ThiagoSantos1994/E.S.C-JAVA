SELECT CASE WHEN EXISTS (
    SELECT 1
    FROM tbd_DetalheDespesasMensais
    WHERE id_Despesa = :idDespesa
      AND id_DetalheDespesa = :idDetalheDespesa
      AND id_Funcionario = :idFuncionario
) THEN CAST(1 AS BIT) ELSE CAST(0 AS BIT) END

