Public Class Form1
    Private Sub Button1_Click(sender As Object, e As EventArgs) Handles btnChon.Click
        lstKetQua.Items.Clear()

        For Each item In clbLop.CheckedItems
            lstKetQua.Items.Add(item)
        Next
    End Sub

    Private Sub Form1_Load(sender As Object, e As EventArgs) Handles MyBase.Load
        Me.BackgroundImage = My.Resources.nen22
        clbLop.Items.Add("17T1")
        clbLop.Items.Add("17T2")
        clbLop.Items.Add("17T3")
        clbLop.Items.Add("17T4")
        clbLop.Items.Add("17T5")
        clbLop.Items.Add("18T1")
        clbLop.Items.Add("18T2")
        clbLop.Items.Add("18T3")
        clbLop.Items.Add("18T4")
        clbLop.Items.Add("18T5")
        clbLop.Items.Add("19T1")
        clbLop.Items.Add("19T2")
        clbLop.Items.Add("19T3")
        clbLop.Items.Add("19T4")
        clbLop.Items.Add("19T5")
    End Sub
End Class
